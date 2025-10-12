package com.example.carbemi.controller;

import com.example.carbemi.dto.SeuilAlerteCreateDTO;
import com.example.carbemi.dto.SeuilAlerteDTO;
import com.example.carbemi.entity.SeuilAlerte;
import com.example.carbemi.mapper.SeuilAlerteMapper;
import com.example.carbemi.service.SeuilAlerteService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/seuils")
public class SeuilAlerteController {

  private final SeuilAlerteService seuilAlerteService;

  @Autowired
  public SeuilAlerteController(SeuilAlerteService seuilAlerteService) {
    this.seuilAlerteService = seuilAlerteService;
  }

  // GET /api/v1/seuils
  @GetMapping
  public List<SeuilAlerteDTO> getAllSeuils() {
    return seuilAlerteService.findAll().stream()
        .map(SeuilAlerteMapper::toDTO)
        .collect(Collectors.toList());
  }

  // GET /api/v1/seuils/{id}
  @GetMapping("/{id}")
  public ResponseEntity<SeuilAlerteDTO> getSeuilById(@PathVariable Long id) {
    SeuilAlerte seuil = seuilAlerteService.findById(id);
    if (seuil != null) {
      return ResponseEntity.ok(SeuilAlerteMapper.toDTO(seuil));
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @PostMapping
  public ResponseEntity<SeuilAlerteDTO> createSeuilAlerte(
      @RequestBody SeuilAlerteCreateDTO seuilAlerteCreateDTO) {
    SeuilAlerte saved =
        seuilAlerteService.create(SeuilAlerteMapper.toCreateEntity(seuilAlerteCreateDTO));
    return ResponseEntity.ok(SeuilAlerteMapper.toDTO(saved));
  }

  // PUT /api/v1/seuils/{id}
  @PutMapping("/{id}")
  public ResponseEntity<SeuilAlerteDTO> updateSeuil(
      @PathVariable Long id, @Valid @RequestBody SeuilAlerteDTO dto) {
    SeuilAlerte existing = seuilAlerteService.findById(id);
    if (existing != null) {
      dto.setId(id);
      SeuilAlerte updated = seuilAlerteService.update(id, SeuilAlerteMapper.toEntity(dto));
      return ResponseEntity.ok(SeuilAlerteMapper.toDTO(updated));
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  // DELETE /api/v1/seuils/{id}
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteSeuil(@PathVariable Long id) {
    SeuilAlerte existing = seuilAlerteService.findById(id);
    if (existing != null) {
      seuilAlerteService.delete(existing);
      return ResponseEntity.ok().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }
}
