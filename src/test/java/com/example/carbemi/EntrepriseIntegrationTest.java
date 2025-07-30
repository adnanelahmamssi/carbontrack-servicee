package com.example.carbemi;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.carbemi.dto.EntrepriseDTO;
import com.example.carbemi.entity.Entreprise;
import com.example.carbemi.repository.EntrepriseRepository;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class EntrepriseIntegrationTest {

  @Autowired private EntrepriseRepository entrepriseRepository;
  @Autowired private EntrepriseTestHelper testHelper;
  @Autowired private TestRestTemplate restTemplate;
  final String baseUrl = "http://localhost:8080/api/v1/entreprises";

  @Test
  void testCreate() {
    EntrepriseDTO created = testHelper.createEntreprise();

    Optional<Entreprise> opt = entrepriseRepository.findById(created.getId());
    assertThat(opt).isPresent();

    Entreprise entity = opt.get();
    assertThat(entity.getNom()).isEqualTo(created.getNom());
  }

  @Test
  void testGetById() {
    EntrepriseDTO created = testHelper.createEntreprise();
    EntrepriseDTO found = testHelper.getEntrepriseById(created.getId());

    assertThat(found.getNom()).isEqualTo(created.getNom());
  }

  @Test
  void testUpdate() {
    EntrepriseDTO created = testHelper.createEntreprise();

    created.setNom("GreenCorp International");

    EntrepriseDTO updated = testHelper.updateEntreprise(created);
    assertThat(updated.getNom()).isEqualTo("GreenCorp International");
  }

  @Test
  void testGetAll() {
    testHelper.createEntreprise();
    EntrepriseDTO[] all = testHelper.getAllEntreprises();
    assertThat(all.length).isEqualTo(1);
  }

  @Test
  void testDelete() {
    EntrepriseDTO created = testHelper.createEntreprise();
    testHelper.deleteEntreprise(created.getId());

    ResponseEntity<String> response =
        restTemplate.getForEntity(baseUrl + "/" + created.getId(), String.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  @Test
  void testGetById_NotFound() {
    UUID randomId = UUID.randomUUID();
    ResponseEntity<EntrepriseDTO> forEntity =
        restTemplate.getForEntity(baseUrl + "/" + randomId, EntrepriseDTO.class);
    assertThat(forEntity.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  @Test
  void testUpdate_NotFound() {
    UUID randomId = UUID.randomUUID();
    EntrepriseDTO dto = new EntrepriseDTO();
    dto.setId(randomId);
    dto.setNom("Inexistant");

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<EntrepriseDTO> request = new HttpEntity<>(dto, headers);

    ResponseEntity<EntrepriseDTO> response =
        restTemplate.exchange(
            baseUrl + "/" + randomId, HttpMethod.PUT, request, EntrepriseDTO.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  @Test
  void testDelete_NotFound() {
    UUID randomId = UUID.randomUUID();

    ResponseEntity<Void> response =
        restTemplate.exchange(baseUrl + "/" + randomId, HttpMethod.DELETE, null, Void.class);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }
}
