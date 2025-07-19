package com.example.carbemi.controller;

import com.example.carbemi.dto.FacteurEmissionCreateDTO;
import com.example.carbemi.dto.FacteurEmissionDTO;
import com.example.carbemi.entity.FacteurEmission;
import com.example.carbemi.exception.ErrorCodes;
import com.example.carbemi.exception.NotFoundException;
import com.example.carbemi.mapper.FacteurEmissionMapper;
import com.example.carbemi.service.FacteurEmissionService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/facteurs")
public class FacteurEmissionController {

  private final FacteurEmissionService service;

  public FacteurEmissionController(FacteurEmissionService service) {
    this.service = service;
  }

  @GetMapping
  public List<FacteurEmissionDTO> getAll() {
    return service.findAll().stream()
        .map(FacteurEmissionMapper::toDTO)
        .collect(Collectors.toList());
  }

  @GetMapping("/{id}")
  public ResponseEntity<FacteurEmissionDTO> getById(@PathVariable Long id) {
    return service
        .findById(id)
        .map(FacteurEmissionMapper::toDTO)
        .map(ResponseEntity::ok)
        .orElseThrow(
            () ->
                new NotFoundException(
                    ErrorCodes.FACTEUR_EMISSION_NOT_FOUND,
                    "Facteur émission introuvable pour id %s".formatted(id)));
  }

  @PostMapping
  public ResponseEntity<FacteurEmissionDTO> create(
      @Valid @RequestBody FacteurEmissionCreateDTO dto) {
    FacteurEmission entity = FacteurEmissionMapper.toCreateEntity(dto);
    FacteurEmission saved = service.save(entity);
    return ResponseEntity.ok(FacteurEmissionMapper.toDTO(saved));
  }

  @PutMapping("/{id}")
  public ResponseEntity<FacteurEmissionDTO> update(
      @PathVariable Long id, @Valid @RequestBody FacteurEmissionDTO dto) {
    return service
        .findById(id)
        .map(
            existing -> {
              dto.setId(id);
              FacteurEmission updated = service.save(FacteurEmissionMapper.toEntity(dto));
              return ResponseEntity.ok(FacteurEmissionMapper.toDTO(updated));
            })
        .orElseThrow(
            () ->
                new NotFoundException(
                    ErrorCodes.FACTEUR_EMISSION_NOT_FOUND,
                    "Facteur émission introuvable pour id %s".formatted(id)));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    return service
        .findById(id)
        .map(
            existing -> {
              service.deleteById(id);
              return ResponseEntity.ok().<Void>build();
            })
        .orElseThrow(
            () ->
                new NotFoundException(
                    ErrorCodes.FACTEUR_EMISSION_NOT_FOUND,
                    "Facteur émission introuvable pour id %s".formatted(id)));
  }
}
