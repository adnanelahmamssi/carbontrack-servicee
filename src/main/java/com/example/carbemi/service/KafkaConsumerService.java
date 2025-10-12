package com.example.carbemi.service;

import com.example.carbemi.entity.SeuilAlerte;
import com.example.carbemi.enums.ActiviteType;
import com.example.carbemi.enums.AlertType;
import com.example.carbemi.repository.SeuilAlerteRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumerService {
  private final ActiviteService activeService; // 2 usages
  public KafkaConsumerService(
      ActiviteService activeService) {
    this.activeService = activeService;
  }

  @KafkaListener(topics = "facteur_emission_events", groupId = "carbon-track-group")
  public void listen(String message) {
    System.out.println("Message reçu : " + message);

    // Extraire l'id facteur supprimé du message JSON
    Long facteurId = extractFacteurIdFromMessage(message);

    if (facteurId != null) {
      activeService.deleteByFacteurEmissionId(facteurId);
    }
  }

  private Long extractFacteurIdFromMessage(String message) {
    try {
      // Exemple basique avec Jackson (ou autre lib JSON)
      ObjectMapper mapper = new ObjectMapper();
      JsonNode node = mapper.readTree(message);
      return node.get("facteurId").asLong();
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }
}
