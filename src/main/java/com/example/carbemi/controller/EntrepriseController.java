package com.example.carbemi.controller;

import com.example.carbemi.dto.EntrepriseCreateDTO;
import com.example.carbemi.dto.EntrepriseDTO;
import com.example.carbemi.entity.Entreprise;
import com.example.carbemi.exception.ErrorCodes;
import com.example.carbemi.exception.NotFoundException;
import com.example.carbemi.mapper.EntrepriseMapper;
import com.example.carbemi.service.EntrepriseService;
import jakarta.validation.Valid;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/entreprises")
public class EntrepriseController {

  private final EntrepriseService service;

  public EntrepriseController(EntrepriseService service) {
    this.service = service;
  }

  @PostMapping
  public EntrepriseDTO create(@Valid @RequestBody EntrepriseCreateDTO entrepriseDto) {
    Entreprise entreprise = EntrepriseMapper.toCreateEntity(entrepriseDto);
    Entreprise saved = service.save(entreprise);
    return EntrepriseMapper.toDTO(saved);
  }

  @GetMapping
  public List<EntrepriseDTO> getAll() {
    return service.getAllEntreprises().stream()
        .map(EntrepriseMapper::toDTO)
        .collect(Collectors.toList());
  }

  @GetMapping("/{id}")
  public ResponseEntity<EntrepriseDTO> getById(@PathVariable UUID id) {
    return service
        .findById(id)
        .map(EntrepriseMapper::toDTO)
        .map(ResponseEntity::ok)
        .orElseThrow(
            () ->
                new NotFoundException(
                    ErrorCodes.ENTREPRISE_NOT_FOUND,
                    "Entreprise introuvable pour id %s".formatted(id)));
  }

  @PutMapping("/{id}")
  public ResponseEntity<EntrepriseDTO> update(
      @PathVariable UUID id, @RequestBody EntrepriseDTO dto) {
    return service
        .findById(id)
        .map(
            existing -> {
              dto.setId(id);
              Entreprise updated = service.save(EntrepriseMapper.toEntity(dto));
              return ResponseEntity.ok(EntrepriseMapper.toDTO(updated));
            })
        .orElseThrow(
            () ->
                new NotFoundException(
                    ErrorCodes.ENTREPRISE_NOT_FOUND,
                    "Entreprise introuvable pour id %s".formatted(id)));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    if (service.findById(id).isPresent()) {
      service.deleteById(id);
      return ResponseEntity.ok().build();
    }
    throw new NotFoundException(
        ErrorCodes.ENTREPRISE_NOT_FOUND, "Entreprise introuvable pour id %s".formatted(id));
  }
}
