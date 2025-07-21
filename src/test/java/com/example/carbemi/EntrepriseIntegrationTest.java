package com.example.carbemi;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.carbemi.dto.EntrepriseCreateDTO;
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
import org.springframework.web.client.HttpClientErrorException;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class EntrepriseIntegrationTest {

    @Autowired private TestRestTemplate restTemplate;
    @Autowired private EntrepriseRepository entrepriseRepository;

    private final String baseUrl = "http://localhost:8080/api/v1/entreprises";

    private EntrepriseDTO createEntreprise() {
        EntrepriseCreateDTO dto = new EntrepriseCreateDTO();
        dto.setNom("GreenCorp");

        ResponseEntity<EntrepriseDTO> response =
                restTemplate.postForEntity(baseUrl, dto, EntrepriseDTO.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        return response.getBody();
    }

    private EntrepriseDTO getEntrepriseById(UUID id) {
        ResponseEntity<EntrepriseDTO> response =
                restTemplate.getForEntity(baseUrl + "/" + id, EntrepriseDTO.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        return response.getBody();
    }

    private EntrepriseDTO updateEntreprise(EntrepriseDTO dto) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<EntrepriseDTO> request = new HttpEntity<>(dto, headers);

        ResponseEntity<EntrepriseDTO> response =
                restTemplate.exchange(baseUrl + "/" + dto.getId(), HttpMethod.PUT, request, EntrepriseDTO.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        return response.getBody();
    }

    private EntrepriseDTO[] getAllEntreprises() {
        ResponseEntity<EntrepriseDTO[]> response =
                restTemplate.getForEntity(baseUrl, EntrepriseDTO[].class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        return response.getBody();
    }

    private void deleteEntreprise(UUID id) {
        restTemplate.delete(baseUrl + "/" + id);

        ResponseEntity<String> response =
                restTemplate.getForEntity(baseUrl + "/" + id, String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    // --- Tests ---

    @Test
    void testCreate() {
        EntrepriseDTO created = createEntreprise();

        Optional<Entreprise> opt = entrepriseRepository.findById(created.getId());
        assertThat(opt).isPresent();

        Entreprise entity = opt.get();
        assertThat(entity.getNom()).isEqualTo(created.getNom());
    }

    @Test
    void testGetById() {
        EntrepriseDTO created = createEntreprise();
        EntrepriseDTO found = getEntrepriseById(created.getId());

        assertThat(found.getNom()).isEqualTo(created.getNom());
    }

    @Test
    void testUpdate() {
        EntrepriseDTO created = createEntreprise();

        created.setNom("GreenCorp International");

        EntrepriseDTO updated = updateEntreprise(created);
        assertThat(updated.getNom()).isEqualTo("GreenCorp International");
    }

    @Test
    void testGetAll() {
        createEntreprise();
        EntrepriseDTO[] all = getAllEntreprises();
        assertThat(all.length).isEqualTo(1);
    }

    @Test
    void testDelete() {
        EntrepriseDTO created = createEntreprise();
        deleteEntreprise(created.getId());

        ResponseEntity<String> response =
                restTemplate.getForEntity(baseUrl + "/" + created.getId(), String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
    @Test
    void testGetById_NotFound() {
        UUID randomId = UUID.randomUUID();
        assertThrows(HttpClientErrorException.NotFound.class, () -> {
            restTemplate.getForEntity(baseUrl + "/" + randomId, EntrepriseDTO.class);
        });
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

        assertThrows(HttpClientErrorException.NotFound.class, () -> {
            restTemplate.exchange(baseUrl + "/" + randomId, HttpMethod.PUT, request, EntrepriseDTO.class);
        });
    }

    @Test
    void testDelete_NotFound() {
        UUID randomId = UUID.randomUUID();
        assertThrows(HttpClientErrorException.NotFound.class, () -> {
            restTemplate.delete(baseUrl + "/" + randomId);
        });
    }

}
