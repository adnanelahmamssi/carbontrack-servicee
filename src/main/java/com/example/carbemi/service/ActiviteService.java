package com.example.carbemi.service;

import com.example.carbemi.client.FacteurEmissionClient;
import com.example.carbemi.dto.ActiviteCreateDTO;
import com.example.carbemi.dto.ActiviteDTO;
import com.example.carbemi.entity.Activite;
import com.example.carbemi.entity.Site;
import com.example.carbemi.exception.ErrorCodes;
import com.example.carbemi.exception.NotFoundException;
import com.example.carbemi.mapper.ActiviteMapper;
import com.example.carbemi.repository.ActiviteRepo;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ActiviteService {
  private final ActiviteRepo activiteRepo;
  private final SiteService siteService;
  private final FacteurEmissionClient facEmissionClient; // OpenFeign client

  @Autowired
  public ActiviteService(
      ActiviteRepo activiteRepo, SiteService siteService, FacteurEmissionClient facEmissionClient) {
    this.activiteRepo = activiteRepo;
    this.siteService = siteService;
    this.facEmissionClient = facEmissionClient;
  }

  public Activite save(ActiviteCreateDTO activiteCreateDTO) {
    Long facteurId = activiteCreateDTO.getFacteurEmissionId();

    Boolean exists = facEmissionClient.existsById(facteurId);

    if (exists == null || !exists) {
      throw new NotFoundException(
          ErrorCodes.FACTEUR_EMISSION_NOT_FOUND,
          "Facteur d’émission introuvable pour id " + facteurId);
    }

    Activite activite = ActiviteMapper.toCreateEntity(activiteCreateDTO);
    activite.setFacteurEmissionId(facteurId);

    UUID idSite = activiteCreateDTO.getSiteId();
    Site site =
        siteService
            .getSiteById(idSite)
            .orElseThrow(() -> new NotFoundException(ErrorCodes.SITE_NOT_FOUND, "Site non trouvé"));

    activite.setSite(site);

    return activiteRepo.save(activite);
  }

  public Activite update(ActiviteDTO activiteDTO) {
    Long facteurId = activiteDTO.getFacteurEmissionId();

    Boolean exists = facEmissionClient.existsById(facteurId);
    if (exists == null || !exists) {
      throw new NotFoundException(
          ErrorCodes.FACTEUR_EMISSION_NOT_FOUND,
          "Facteur d’émission introuvable pour id " + facteurId);
    }

    Activite activite = ActiviteMapper.toEntity(activiteDTO);
    activite.setFacteurEmissionId(facteurId);

    UUID idSite = activiteDTO.getSiteId();
    Site site =
        siteService
            .getSiteById(idSite)
            .orElseThrow(() -> new NotFoundException(ErrorCodes.SITE_NOT_FOUND, "Site non trouvé"));

    activite.setSite(site);

    return activiteRepo.save(activite);
  }

  public List<Activite> getAllActivites() {
    return activiteRepo.findAll();
  }

  public Optional<Activite> findById(UUID id) {
    return activiteRepo.findById(id);
  }

  public void deleteById(UUID id) {
    activiteRepo.deleteById(id);
  }

  public void deleteByFacteurEmissionId(Long facteurId) {
    List<Activite> activites = activiteRepo.findByFacteurEmissionId(facteurId);
    activiteRepo.deleteAll(activites);
  }

  public List<Activite> findByEntrepriseAndDateBetween(
      UUID entrepriseId, LocalDate debut, LocalDate fin) {
    // On suppose que tes Activites sont liées à Site, et Site est lié à Entreprise
    return activiteRepo.findBySiteEntrepriseIdAndDateBetween(entrepriseId, debut, fin);
  }
}
