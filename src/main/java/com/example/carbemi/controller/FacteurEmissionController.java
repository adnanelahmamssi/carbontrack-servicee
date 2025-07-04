package com.example.carbemi.controller;

import com.example.carbemi.dto.FacteurEmissionCreateDTO;
import com.example.carbemi.dto.FacteurEmissionDTO;
import com.example.carbemi.entity.FacteurEmission;
import com.example.carbemi.mapper.FacteurEmissionMapper;
import com.example.carbemi.service.FacteurEmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/facteurs")
public class FacteurEmissionController {

    private final FacteurEmissionService service;

    public FacteurEmissionController(FacteurEmissionService service) {
        this.service = service;
    }

    @GetMapping
    public List<FacteurEmissionDTO> getAll() {
        // java 7

       /* List<FacteurEmission> all = service.findAll();
          List<FacteurEmissionDTO> result = new ArrayList<>();
          for (FacteurEmission facteurEmission : all) {
              FacteurEmissionDTO dto = FacteurEmissionMapper.toDTO(facteurEmission);
              result.add(dto);
          }
          return result;*/

        // java 8
        return service.findAll().stream()
//                .map(facteurEmission -> {
//                   System.out.println("xxxx");
//                   return FacteurEmissionMapper.toDTO(facteurEmission);
//                })  //TODO la manière classique avec accolades et return parceque plusieurs lignes de traitement 39 et 40
//
//                .map(facteurEmission -> FacteurEmissionMapper.toDTO(facteurEmission))  //TODO la manière classique sans accolades sans return

                //TODO map ??  MAP SUR UN STREAM transforme tout élement du stream (boucler et transformer)
                .map(FacteurEmissionMapper::toDTO)   //TODO method reference
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacteurEmissionDTO> getById(@PathVariable Long id) {
        return service.findById(id)
                //TODO MAP SUR OPTIONAL
                .map(FacteurEmissionMapper::toDTO) //TODO on suppose que findById != Optional.empty() , (optional 3amr)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); //TODO  si Optional.empty() c'est à dire FacteurEmission est null
    }

    @PostMapping
    public FacteurEmissionDTO create(@RequestBody FacteurEmissionCreateDTO dto) {
        FacteurEmission entity = FacteurEmissionMapper.toCreateEntity(dto);
        FacteurEmission saved = service.save(entity);
        return FacteurEmissionMapper.toDTO(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacteurEmissionDTO> update(@PathVariable Long id, @RequestBody FacteurEmissionDTO dto) {
        return service.findById(id)
                .map(existing -> {
                    dto.setId(id);
                    FacteurEmission updated = service.save(FacteurEmissionMapper.toEntity(dto));
                    return ResponseEntity.ok(FacteurEmissionMapper.toDTO(updated));
                })
                .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.findById(id).isPresent()) {
            service.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
