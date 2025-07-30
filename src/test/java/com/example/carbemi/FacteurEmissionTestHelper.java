package com.example.carbemi;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.carbemi.dto.FacteurEmissionCreateDTO;
import com.example.carbemi.dto.FacteurEmissionDTO;
import com.example.carbemi.entity.FacteurEmission;
import com.example.carbemi.repository.FacteurEmissionRepo;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.stereotype.Component;

@Component
class FacteurEmissionTestHelper {

  @Autowired private FacteurEmissionRepo facteurEmissionRepo;
  @Autowired private TestRestTemplate restTemplate;

  private final String baseUrl = "http://localhost:8080/api/v1/facteurs";

  FacteurEmissionDTO createFacteur() {
    FacteurEmissionCreateDTO dto = new FacteurEmissionCreateDTO();
    dto.setNom("Diesel");
    dto.setSource("Transport");
    dto.setUnite("kgCO2e/L");
    dto.setRatio(new BigDecimal("2.68"));

    ResponseEntity<FacteurEmissionDTO> response =
        restTemplate.postForEntity(baseUrl, dto, FacteurEmissionDTO.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
    return response.getBody();
  }

  FacteurEmission createFacteurEmission() {
    return facteurEmissionRepo.save(
        new FacteurEmission("Diesel", "Transport", "kgCO2e/L", new BigDecimal("2.68")));
  }

  FacteurEmissionDTO getFacteurById(Long id) {
    ResponseEntity<FacteurEmissionDTO> response =
        restTemplate.getForEntity(baseUrl + "/" + id, FacteurEmissionDTO.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
    return response.getBody();
  }

  FacteurEmissionDTO updateFacteur(FacteurEmissionDTO dto) {
    dto.setNom("Diesel Updated");
    dto.setSource("Transport routier");
    dto.setRatio(new BigDecimal("2.80"));

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<FacteurEmissionDTO> request = new HttpEntity<>(dto, headers);

    ResponseEntity<FacteurEmissionDTO> response =
        restTemplate.exchange(
            baseUrl + "/" + dto.getId(), HttpMethod.PUT, request, FacteurEmissionDTO.class);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
    return response.getBody();
  }

  FacteurEmissionDTO[] getAllFacteurs() {
    ResponseEntity<FacteurEmissionDTO[]> response =
        restTemplate.getForEntity(baseUrl, FacteurEmissionDTO[].class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();

    return response.getBody();
  }

  void deleteFacteur(Long id) {
    restTemplate.delete(baseUrl + "/" + id);

    ResponseEntity<String> response = restTemplate.getForEntity(baseUrl + "/" + id, String.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }
}
