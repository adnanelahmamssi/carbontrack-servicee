package com.example.carbemi.controller;
import com.example.carbemi.dto.ActiviteDTO;
import com.example.carbemi.entity.Activite;
import com.example.carbemi.mapper.ActiviteMapper;
import com.example.carbemi.service.ActiviteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/Activites")
public class ActiviteController {
    private final ActiviteService activiteService;
    @Autowired
    public ActiviteController(ActiviteService activiteService) {
        this.activiteService = activiteService;
    }
@GetMapping
    public List<ActiviteDTO> getAllActivites() {
        return activiteService.getAllActivites().stream().map(ActiviteMapper::toDTO).collect(Collectors.toList());
}
@GetMapping("/{id}")
public ResponseEntity <ActiviteDTO> getActiviteById(@PathVariable UUID id) {
    return activiteService.findById(id)
            .map(ActiviteMapper::toDTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}
@PostMapping
    public ActiviteDTO create(@RequestBody ActiviteDTO activiteDto) {
        Activite activite=ActiviteMapper.toEntity(activiteDto);
        Activite saved =  activiteService.save(activite);
        return ActiviteMapper.toDTO(saved);
}
@PutMapping("/{id}")
    public ResponseEntity<ActiviteDTO> update(@PathVariable UUID id,@RequestBody ActiviteDTO activiteDto) {
    return activiteService.findById(id)
            .map(existing -> {
                activiteDto.setId(id);
                Activite updated = activiteService.save(ActiviteMapper.toEntity(activiteDto));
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
