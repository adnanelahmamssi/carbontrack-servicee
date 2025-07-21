package com.example.carbemi;

import static org.assertj.core.api.Assertions.assertThat;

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
    return response.getBody();
  }

  public FacteurEmissionDTO[] getAllFacteurs() {
    ResponseEntity<FacteurEmissionDTO[]> response =
        restTemplate.getForEntity(baseUrl, FacteurEmissionDTO[].class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    FacteurEmissionDTO[] list = response.getBody();

    System.out.println("======= Liste des Facteurs d'Émission =======");
    if (list != null) {
      for (FacteurEmissionDTO f : list) {
        System.out.println(
            "ID     : "
                + f.getId()
                + "\n"
                + "Nom    : "
                + f.getNom()
                + "\n"
                + "Source : "
                + f.getSource()
                + "\n"
                + "Unité  : "
                + f.getUnite()
                + "\n"
                + "Ratio  : "
                + f.getRatio()
                + "\n"
                + "--------------------------------------------");
      }
    } else {
      System.out.println("❌ Aucun facteur trouvé.");
    }
    System.out.println("==============================================");

    return list;
  }

  public void deleteFacteur(Long id) {
    restTemplate.delete(baseUrl + "/" + id);

    ResponseEntity<String> response = restTemplate.getForEntity(baseUrl + "/" + id, String.class);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
  }

  // Tests unitaires indépendants :

  @Test
  void testCreate() throws InterruptedException {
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
    System.out.println(
        "====== FacteurEmissionDTO ======\n"
            + "ID     : "
            + created.getId()
            + "\n"
            + "Nom    : "
            + found.getNom()
            + "\n"
            + "Source : "
            + found.getSource()
            + "\n"
            + "Unité  : "
            + found.getUnite()
            + "\n"
            + "Ratio  : "
            + found.getRatio()
            + "\n"
            + "================================");
    assertThat(found.getNom()).isEqualTo("Diesel");
  }

  @Test
  void testUpdate() throws InterruptedException {
    FacteurEmissionDTO created = createFacteur();
    FacteurEmissionDTO updated = updateFacteur(created);
    assertThat(updated.getNom()).isEqualTo("Diesel Updated");
    System.out.println(
        "Tu peux consulter la H2 Console maintenant sur http://localhost:8080/h2-console");
    // 5 minute
  }

  @Test
  void testGetAll() throws InterruptedException {
    createFacteurEmission();
    createFacteurEmission();
    FacteurEmissionDTO[] all = getAllFacteurs();
    assertThat(all.length).isEqualTo(2);
  }

  @Test
  void testDelete() throws InterruptedException {
    FacteurEmissionDTO created = createFacteur();
    deleteFacteur(created.getId());
    System.out.println(
        "Tu peux consulter la H2 Console maintenant sur http://localhost:{port}/h2-console");
    // 5 minute
  }
}
