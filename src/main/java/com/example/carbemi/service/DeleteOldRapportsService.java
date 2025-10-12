package com.example.carbemi.service;

import com.example.carbemi.entity.RapportMensuel;
import com.example.carbemi.repository.RapportMensuelRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DeleteOldRapportsService {

  private final RapportMensuelRepository rapportMensuelRepository;
  private final EntrepriseService entrepriseService;

  // 🔹 Injection par constructeur (recommandée en Spring Boot)
  public DeleteOldRapportsService(
      RapportMensuelRepository rapportMensuelRepository, EntrepriseService entrepriseService) {
    this.rapportMensuelRepository = rapportMensuelRepository;
    this.entrepriseService = entrepriseService;
  }

  public void supprimerOldRapports() {
    List<RapportMensuel> rapportMensuels = rapportMensuelRepository.findAll();
    for (RapportMensuel rapportMensuel : rapportMensuels) {
      Long rapportid = rapportMensuel.getId();
      if (rapportMensuel.getEntreprise() == null) {
        rapportMensuelRepository.deleteById(rapportid);
      }
    }
  }
}
