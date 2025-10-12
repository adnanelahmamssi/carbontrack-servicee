package com.example.carbemi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.carbemi.dto.ActiviteCreateDTO;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired; // <--- important
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate; // <--- important
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ActiviteIntegrationTest {

  private WireMockServer wireMockServer;

  @Autowired private TestRestTemplate restTemplate; // <--- injection ici

  @BeforeEach
  void setupMock() {
    wireMockServer = new WireMockServer(WireMockConfiguration.options().port(8081));
    wireMockServer.start();

    wireMockServer.stubFor(
        WireMock.get("/api/v1/facteurs/1/exists")
            .willReturn(
                WireMock.aResponse()
                    .withHeader("Content-Type", "application/json")
                    .withBody("true")));
  }

  @AfterEach
  void teardown() {
    wireMockServer.stop();
  }

  @Test
  void testCreerActiviteAvecFacteurExistant() {
    ActiviteCreateDTO dto = new ActiviteCreateDTO();
    dto.setType("TRANSPORT");
    dto.setValeur(new BigDecimal("100"));
    dto.setUnite("km");
    dto.setFacteurEmissionId(1L);
    dto.setDate(LocalDate.now());
    dto.setSiteId(UUID.randomUUID());

    ResponseEntity<String> response =
        restTemplate.postForEntity("/api/v1/activites", dto, String.class);

    assertEquals(HttpStatus.OK, response.getStatusCode());
  }
}
