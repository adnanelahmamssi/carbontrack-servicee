package com.example.carbemi.controller;

import com.example.carbemi.dto.SiteCreateDTO;
import com.example.carbemi.dto.SiteDTO;
import com.example.carbemi.entity.Site;
import com.example.carbemi.exception.ErrorCodes;
import com.example.carbemi.exception.NotFoundException;
import com.example.carbemi.mapper.SiteMapper;
import com.example.carbemi.service.SiteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/sites")
public class SiteController {

    private final SiteService siteService;

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    @PostMapping
    public SiteDTO create(@Valid @RequestBody SiteCreateDTO dto) {
        Site site = siteService.createSite(dto);
        return SiteMapper.toDTO(site);
    }

    @GetMapping
    public List<SiteDTO> getAll() {
        return siteService.getAllSites().stream()
                .map(SiteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SiteDTO> getById(@PathVariable UUID id) {
        return siteService.getSiteById(id)
                .map(SiteMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() ->
                         new NotFoundException(ErrorCodes.SITE_NOT_FOUND,"Site introuvable pour id %s".formatted(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SiteDTO> update(@PathVariable UUID id, @RequestBody SiteDTO dto) {
        if (siteService.getSiteById(id).isEmpty()) {
            throw new NotFoundException(ErrorCodes.SITE_NOT_FOUND,"Site introuvable pour id %s".formatted(id));
        }
        dto.setId(id);
        Site site = siteService.updateSite(id, dto);
        return ResponseEntity.ok(SiteMapper.toDTO(site));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        if (siteService.getSiteById(id).isPresent()) {
            siteService.deleteSite(id);
            return ResponseEntity.ok().build();
        }
        throw new NotFoundException(ErrorCodes.SITE_NOT_FOUND,"Site introuvable pour id %s".formatted(id));
    }
}
