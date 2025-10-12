package com.example.carbemi.controller;

import com.example.carbemi.client.FacteurEmissionClient;
import com.example.carbemi.dto.ActiviteCreateDTO;
import com.example.carbemi.dto.ActiviteDTO;
import com.example.carbemi.entity.Activite;
import com.example.carbemi.exception.ErrorCodes;
import com.example.carbemi.exception.NotFoundException;
import com.example.carbemi.mapper.ActiviteMapper;
import com.example.carbemi.service.ActiviteService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/activites")
public class ActiviteController {
  private final ActiviteService activiteService;
  private final FacteurEmissionClient client;

  @Autowired
  public ActiviteController(ActiviteService activiteService, FacteurEmissionClient client) {
    this.activiteService = activiteService;
    this.client = client;
  }

  @GetMapping
  public List<ActiviteDTO> getAllActivites() {
    return activiteService.getAllActivites().stream()
        .map(ActiviteMapper::toDTO)
        .collect(Collectors.toList());
  }

  @GetMapping("/facteur-exists/{id}")
  public ResponseEntity<Boolean> checkFacteurExists(@PathVariable Long id) {
    return ResponseEntity.ok(client.existsById(id));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ActiviteDTO> getActiviteById(@PathVariable UUID id) {
    return activiteService
        .findById(id)
        .map(ActiviteMapper::toDTO)
        .map(ResponseEntity::ok)
        .orElseThrow(
            () ->
                new NotFoundException(
                    ErrorCodes.ACTIVITE_NOT_FOUND,
                    "Activité introuvable pour id %s".formatted(id)));
  }

  @PostMapping
  public ResponseEntity<ActiviteDTO> create(@Valid @RequestBody ActiviteCreateDTO activiteDto) {
    Activite saved = activiteService.save(activiteDto);
    return ResponseEntity.ok(ActiviteMapper.toDTO(saved));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ActiviteDTO> update(
      @PathVariable UUID id, @Valid @RequestBody ActiviteDTO activiteDto) {
    return activiteService
        .findById(id)
        .map(
            existing -> {
              activiteDto.setId(id);
              Activite updated = activiteService.update(activiteDto);
              return ResponseEntity.ok(ActiviteMapper.toDTO(updated));
            })
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    if (activiteService.findById(id).isPresent()) {
      activiteService.deleteById(id);
      return ResponseEntity.ok().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }
}
