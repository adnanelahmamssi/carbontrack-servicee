package com.example.carbemi;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.carbemi.dto.FacteurEmissionDTO;
import com.example.carbemi.entity.FacteurEmission;
import com.example.carbemi.repository.FacteurEmissionRepo;
import java.math.BigDecimal;
import java.util.Optional;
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
public class FacteurEmissionIntegrationTest {

  @Autowired private TestRestTemplate restTemplate;
  @Autowired private FacteurEmissionTestHelper facteurEmissionTestHelper;
  @Autowired private FacteurEmissionRepo facteurEmissionRepo;
  private final String baseUrl = "http://localhost:8080/api/v1/facteurs";

  @Test
  void testCreate() {

    FacteurEmissionDTO created = facteurEmissionTestHelper.createFacteur();
    Optional<FacteurEmission> facteurOpt = facteurEmissionRepo.findById(created.getId());
    assertThat(facteurOpt).isPresent();

    FacteurEmission facteur = facteurOpt.get();
    assertThat(facteur.getNom()).isEqualTo(created.getNom());
    assertThat(facteur.getRatio()).isEqualTo(created.getRatio());
    assertThat(facteur.getUnite()).isEqualTo(created.getUnite());
    assertThat(facteur.getSource()).isEqualTo(created.getSource());
  }

  @Test
  void testGetById() {
    FacteurEmissionDTO created = facteurEmissionTestHelper.createFacteur();
    FacteurEmissionDTO found = facteurEmissionTestHelper.getFacteurById(created.getId());

    assertThat(found).isNotNull();
    assertThat(found.getNom()).isEqualTo("Diesel");
    assertThat(found.getId()).isEqualTo(created.getId());
  }

  @Test
  void testGetById_NotFound() {
    Long nonExistingId = 9999L;
    ResponseEntity<FacteurEmissionDTO> response =
        restTemplate.getForEntity(baseUrl + "/" + nonExistingId, FacteurEmissionDTO.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  @Test
  void testUpdate() {
    FacteurEmissionDTO created = facteurEmissionTestHelper.createFacteur();
    FacteurEmissionDTO updated = facteurEmissionTestHelper.updateFacteur(created);

    assertThat(updated).isNotNull();
    assertThat(updated.getNom()).isEqualTo("Diesel Updated");
    assertThat(updated.getSource()).isEqualTo("Transport routier");
    assertThat(updated.getRatio()).isEqualTo(new BigDecimal("2.80"));
  }

  @Test
  void testUpdate_NotFound() {
    Long nonExistingId = 9999L;
    FacteurEmissionDTO dto = new FacteurEmissionDTO();
    dto.setId(nonExistingId);
    dto.setNom("NonExisting");
    dto.setSource("None");
    dto.setUnite("unit");
    dto.setRatio(BigDecimal.ONE);

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<FacteurEmissionDTO> request = new HttpEntity<>(dto, headers);

    ResponseEntity<FacteurEmissionDTO> response =
        restTemplate.exchange(
            baseUrl + "/" + nonExistingId, HttpMethod.PUT, request, FacteurEmissionDTO.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  @Test
  void testGetAll() {
    facteurEmissionTestHelper.createFacteurEmission();
    facteurEmissionTestHelper.createFacteurEmission();

    FacteurEmissionDTO[] all = facteurEmissionTestHelper.getAllFacteurs();
    assertThat(all).isNotNull();
    assertThat(all.length).isEqualTo(2);
  }

  @Test
  void testDelete() {
    FacteurEmissionDTO created = facteurEmissionTestHelper.createFacteur();
    facteurEmissionTestHelper.deleteFacteur(created.getId());

    Optional<FacteurEmission> facteur = facteurEmissionRepo.findById(created.getId());
    assertThat(facteur).isEmpty();
  }

  @Test
  void testDelete_NotFound() {
    Long nonExistingId = 9999L;
    ResponseEntity<Void> response =
        restTemplate.exchange(baseUrl + "/" + nonExistingId, HttpMethod.DELETE, null, Void.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }
}
