package com.example.carbemi.controller;

import com.example.carbemi.dto.RapportMensuelCreateDTO;
import com.example.carbemi.dto.RapportMensuelDTO;
import com.example.carbemi.entity.RapportMensuel;
import com.example.carbemi.exception.ErrorCodes;
import com.example.carbemi.exception.NotFoundException;
import com.example.carbemi.mapper.RapportMensuelMapper;
import com.example.carbemi.service.RapportMensuelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/rapports")
public class RapportMensuelController {

    private final RapportMensuelService service;

    public RapportMensuelController(RapportMensuelService service) {
        this.service = service;
    }

    @PostMapping
    public RapportMensuelDTO create(@Valid @RequestBody RapportMensuelCreateDTO dto) {
        RapportMensuel rapport = service.create(dto);
        return RapportMensuelMapper.toDTO(rapport);
    }

    @GetMapping
    public List<RapportMensuelDTO> getAll() {
        return service.getAll().stream()
                .map(RapportMensuelMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RapportMensuelDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(RapportMensuelMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() ->
                        new NotFoundException(ErrorCodes.RAPPORT_MENSUEL_NOT_FOUND, "Rapport introuvable pour id %s".formatted(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RapportMensuelDTO> update(@PathVariable Long id, @RequestBody RapportMensuelDTO dto) {
        if (service.getById(id).isEmpty()) {
            throw new NotFoundException(ErrorCodes.RAPPORT_MENSUEL_NOT_FOUND, "Rapport introuvable pour id %s".formatted(id));
        }
        dto.setId(id);
        RapportMensuel updated = service.update(id, dto);
        return ResponseEntity.ok(RapportMensuelMapper.toDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.getById(id).isPresent()) {
            service.delete(id);
            return ResponseEntity.ok().build();
        }
        throw new NotFoundException(ErrorCodes.RAPPORT_MENSUEL_NOT_FOUND, "Rapport introuvable pour id %s".formatted(id));
    }
}
