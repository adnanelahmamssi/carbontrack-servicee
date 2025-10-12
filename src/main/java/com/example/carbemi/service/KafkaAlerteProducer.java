package com.example.carbemi.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class KafkaAlerteProducer {

  private final KafkaTemplate<String, String> kafkaTemplate;
  private final ObjectMapper objectMapper;

  public KafkaAlerteProducer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
    this.kafkaTemplate = kafkaTemplate;
    this.objectMapper = objectMapper;
  }

  public void sendAlerte(UUID entrepriseId, String activiteType, BigDecimal seuilPermis, BigDecimal emission) {
    try {
      Map<String, Object> event = new HashMap<>();
      event.put("entrepriseId", entrepriseId.toString());
      event.put("activiteType", activiteType);
      event.put("seuilPermis", seuilPermis);
      event.put("emission", emission);
      event.put("date", Instant.now().toString()); // ✅ include timestamp

      String message = objectMapper.writeValueAsString(event);
      kafkaTemplate.send("alerte_topic", message);

      System.out.println("✅ Alerte envoyée à Kafka : " + message);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
