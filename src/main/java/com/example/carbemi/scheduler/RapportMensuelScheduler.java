package com.example.carbemi.scheduler;

import com.example.carbemi.service.RapportMensuelService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RapportMensuelScheduler {

  private final RapportMensuelService rapportMensuelService;

  public RapportMensuelScheduler(RapportMensuelService rapportMensuelService) {
    this.rapportMensuelService = rapportMensuelService;
  }

  // Toutes les 10 secondes (pour test)
  @Scheduled(fixedRate = 10000)
  public void lancerGenerationRapport() {
    rapportMensuelService.genererRapportsAutomatiques();
  }
}
