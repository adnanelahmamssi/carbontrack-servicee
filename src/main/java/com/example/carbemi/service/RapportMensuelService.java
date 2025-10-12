package com.example.carbemi.service;

import com.example.carbemi.client.FacteurEmissionClient;
import com.example.carbemi.dto.RapportMensuelCreateDTO;
import com.example.carbemi.dto.RapportMensuelDTO;
import com.example.carbemi.entity.*;
import com.example.carbemi.mapper.RapportMensuelMapper;
import com.example.carbemi.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class RapportMensuelService {

  private final RapportMensuelRepository rapportMensuelRepository;
  private final EntrepriseService entrepriseService;
  private final DeleteOldRapportsService deleteOldRapportsService;
  private final ActiviteRepo activiteRepo;
  private final FacteurEmissionClient facteurEmissionClient;
  private final SeuilAlerteRepository seuilAlerteRepository;
  private final KafkaAlerteProducer kafkaAlerteProducer;

  public RapportMensuelService(
          RapportMensuelRepository rapportMensuelRepository,
          EntrepriseService entrepriseService,
          DeleteOldRapportsService deleteOldRapportsService,
          ActiviteRepo activiteRepo,
          FacteurEmissionClient facteurEmissionClient,
          SeuilAlerteRepository seuilAlerteRepository,
          KafkaAlerteProducer kafkaAlerteProducer
  ) {
    this.rapportMensuelRepository = rapportMensuelRepository;
    this.entrepriseService = entrepriseService;
    this.deleteOldRapportsService = deleteOldRapportsService;
    this.activiteRepo = activiteRepo;
    this.facteurEmissionClient = facteurEmissionClient;
    this.seuilAlerteRepository = seuilAlerteRepository;
    this.kafkaAlerteProducer = kafkaAlerteProducer;
  }

  public RapportMensuel create(RapportMensuelCreateDTO dto) {
    Entreprise entreprise = entrepriseService.findById(dto.getEntrepriseId()).orElseThrow();
    RapportMensuel rapport = RapportMensuelMapper.toCreateEntity(dto, entreprise);
    return rapportMensuelRepository.save(rapport);
  }

  public List<RapportMensuel> getAll() {
    return rapportMensuelRepository.findAll();
  }

  public Optional<RapportMensuel> getById(Long id) {
    return rapportMensuelRepository.findById(id);
  }

  public RapportMensuel update(Long id, RapportMensuelDTO dto) {
    Entreprise entreprise = entrepriseService.findById(dto.getEntrepriseId()).orElseThrow();
    return rapportMensuelRepository.findById(id)
            .map(existing -> {
              RapportMensuel updated = RapportMensuelMapper.toEntity(dto, entreprise);
              updated.setId(existing.getId());
              return rapportMensuelRepository.save(updated);
            })
            .orElseThrow();
  }

  public void delete(Long id) {
    rapportMensuelRepository.deleteById(id);
  }

  public void genererRapportsAutomatiques() {
    LocalDate debutMois = LocalDate.now().withDayOfMonth(1);
    LocalDate finMois = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());

    List<Entreprise> entreprises = entrepriseService.getAllEntreprises();

    for (Entreprise entreprise : entreprises) {
      BigDecimal totalCO2 = BigDecimal.ZERO;

      // Récupérer toutes les activités du mois
      List<Activite> activites =
              activiteRepo.findBySiteEntrepriseIdAndDateBetween(
                      entreprise.getId(),
                      debutMois,
                      finMois
              );

      System.out.printf("📊 Entreprise: %s | Activités trouvées: %d%n",
              entreprise.getNom(), activites.size());

      for (Activite activite : activites) {
        var facteur = facteurEmissionClient.getFacteurById(activite.getFacteurEmissionId());

        if (facteur == null || activite.getValeur() == null) {
          System.out.printf("⚠️ Skipped activity %s (missing facteur or valeur)%n",
                  activite.getType());
          continue;
        }

        BigDecimal ratio = facteur.getRatio() != null ? facteur.getRatio() : BigDecimal.ZERO;
        BigDecimal emission = activite.getValeur().multiply(ratio);
        totalCO2 = totalCO2.add(emission);

        System.out.printf("🔍 Activité=%s | Valeur=%s | Ratio=%s | Émission=%s%n",
                activite.getType(), activite.getValeur(), ratio, emission);

        // Vérifier seuil d'alerte
        List<SeuilAlerte> seuils = seuilAlerteRepository.findByScope(activite.getType());
        if (!seuils.isEmpty()) {
          SeuilAlerte seuil = seuils.get(0);
          if (emission.compareTo(seuil.getSeuil()) > 0) {
            kafkaAlerteProducer.sendAlerte(
                    entreprise.getId(),
                    activite.getType().name(),
                    seuil.getSeuil(),
                    emission
            );
            System.out.printf("🚨 Alerte déclenchée! Activité=%s | Seuil=%s | Émission=%s%n",
                    activite.getType(), seuil.getSeuil(), emission);
          }
        }
      }

      deleteOldRapportsService.supprimerOldRapports();

      RapportMensuelCreateDTO dto = new RapportMensuelCreateDTO();
      dto.setEntrepriseId(entreprise.getId());
      dto.setMonth(debutMois);
      dto.setTotalCO2(totalCO2);

      RapportMensuel rapport = RapportMensuelMapper.toCreateEntity(dto, entreprise);
      rapportMensuelRepository.save(rapport);

      System.out.printf("✅ Rapport mensuel généré pour %s | Total CO2 = %s%n",
              entreprise.getNom(), totalCO2);
    }
  }
}
