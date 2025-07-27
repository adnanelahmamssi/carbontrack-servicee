package com.example.carbemi;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.carbemi.dto.FacteurEmissionCreateDTO;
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
import org.springframework.web.client.HttpClientErrorException;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class FacteurEmissionIntegrationTest {

  @Autowired private TestRestTemplate restTemplate;
  @Autowired private FacteurEmissionRepo facteurEmissionRepo;

  private final String baseUrl = "http://localhost:8080/api/v1/facteurs";

  public FacteurEmissionDTO createFacteur() {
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

  private FacteurEmission createFacteurEmission() {
    return facteurEmissionRepo.save(
            new FacteurEmission("Diesel", "Transport", "kgCO2e/L", new BigDecimal("2.68")));
  }

  public FacteurEmissionDTO getFacteurById(Long id) {
    ResponseEntity<FacteurEmissionDTO> response =
            restTemplate.getForEntity(baseUrl + "/" + id, FacteurEmissionDTO.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
    return response.getBody();
  }

  public FacteurEmissionDTO updateFacteur(FacteurEmissionDTO dto) {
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

  public FacteurEmissionDTO[] getAllFacteurs() {
    ResponseEntity<FacteurEmissionDTO[]> response =
            restTemplate.getForEntity(baseUrl, FacteurEmissionDTO[].class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();

    return response.getBody();
  }

  public void deleteFacteur(Long id) {
    restTemplate.delete(baseUrl + "/" + id);

    ResponseEntity<String> response = restTemplate.getForEntity(baseUrl + "/" + id, String.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  // ========== TESTS ==========

  @Test
  void testCreate() {
    FacteurEmissionDTO created = createFacteur();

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
    FacteurEmissionDTO created = createFacteur();
    FacteurEmissionDTO found = getFacteurById(created.getId());

    assertThat(found).isNotNull();
    assertThat(found.getNom()).isEqualTo("Diesel");
    assertThat(found.getId()).isEqualTo(created.getId());
  }

  @Test
  void testGetById_NotFound() {
    Long nonExistingId = 9999L;
    HttpClientErrorException ex =
            assertThrows(
                    HttpClientErrorException.class,
                    () -> restTemplate.getForEntity(baseUrl + "/" + nonExistingId, FacteurEmissionDTO.class));
    assertThat(ex.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  @Test
  void testUpdate() {
    FacteurEmissionDTO created = createFacteur();
    FacteurEmissionDTO updated = updateFacteur(created);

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
    dto.setRatio(new BigDecimal("0.0"));

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<FacteurEmissionDTO> request = new HttpEntity<>(dto, headers);

    HttpClientErrorException ex =
            assertThrows(
                    HttpClientErrorException.class,
                    () ->
                            restTemplate.exchange(
                                    baseUrl + "/" + nonExistingId, HttpMethod.PUT, request, FacteurEmissionDTO.class));
    assertThat(ex.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  @Test
  void testGetAll() {
    createFacteurEmission();
    createFacteurEmission();

    FacteurEmissionDTO[] all = getAllFacteurs();
    assertThat(all).isNotNull();
    assertThat(all.length).isEqualTo(2);
  }

  @Test
  void testDelete() {
    FacteurEmissionDTO created = createFacteur();
    deleteFacteur(created.getId());

    Optional<FacteurEmission> facteur = facteurEmissionRepo.findById(created.getId());
    assertThat(facteur).isEmpty();
  }

  @Test
  void testDelete_NotFound() {
    Long nonExistingId = 9999L;
    HttpClientErrorException ex =
            assertThrows(
                    HttpClientErrorException.class,
                    () -> restTemplate.delete(baseUrl + "/" + nonExistingId));
    // Optional: verify GET also returns 404 after attempted delete on non-existing
    HttpClientErrorException getEx =
            assertThrows(
                    HttpClientErrorException.class,
                    () -> restTemplate.getForEntity(baseUrl + "/" + nonExistingId, FacteurEmissionDTO.class));
    assertThat(getEx.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }
}
