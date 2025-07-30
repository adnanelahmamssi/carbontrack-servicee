package com.example.carbemi;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.carbemi.dto.EntrepriseCreateDTO;
import com.example.carbemi.dto.EntrepriseDTO;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.stereotype.Component;

@Component
class EntrepriseTestHelper {

  @Autowired private TestRestTemplate restTemplate;

  final String baseUrl = "http://localhost:8080/api/v1/entreprises";

  EntrepriseDTO createEntreprise() {
    EntrepriseCreateDTO dto = new EntrepriseCreateDTO();
    dto.setNom("GreenCorp");

    ResponseEntity<EntrepriseDTO> response =
        restTemplate.postForEntity(baseUrl, dto, EntrepriseDTO.class);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
    return response.getBody();
  }

  EntrepriseDTO getEntrepriseById(UUID id) {
    ResponseEntity<EntrepriseDTO> response =
        restTemplate.getForEntity(baseUrl + "/" + id, EntrepriseDTO.class);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
    return response.getBody();
  }

  EntrepriseDTO updateEntreprise(EntrepriseDTO dto) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<EntrepriseDTO> request = new HttpEntity<>(dto, headers);

    ResponseEntity<EntrepriseDTO> response =
        restTemplate.exchange(
            baseUrl + "/" + dto.getId(), HttpMethod.PUT, request, EntrepriseDTO.class);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
    return response.getBody();
  }

  EntrepriseDTO[] getAllEntreprises() {
    ResponseEntity<EntrepriseDTO[]> response =
        restTemplate.getForEntity(baseUrl, EntrepriseDTO[].class);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
    return response.getBody();
  }

  void deleteEntreprise(UUID id) {
    restTemplate.delete(baseUrl + "/" + id);

    ResponseEntity<String> response = restTemplate.getForEntity(baseUrl + "/" + id, String.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }
}
