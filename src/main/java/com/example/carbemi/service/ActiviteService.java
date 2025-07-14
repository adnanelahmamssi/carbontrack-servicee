package com.example.carbemi.service;

import com.example.carbemi.dto.ActiviteCreateDTO;
import com.example.carbemi.dto.ActiviteDTO;
import com.example.carbemi.entity.Activite;
import com.example.carbemi.entity.FacteurEmission;
import com.example.carbemi.entity.Site;
import com.example.carbemi.exception.ErrorCodes;
import com.example.carbemi.exception.NotFoundException;
import com.example.carbemi.mapper.ActiviteMapper;
import com.example.carbemi.repository.ActiviteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ActiviteService {
    private final ActiviteRepo activiteRepo;
    private final FacteurEmissionService facteurEmissionService;
    private final SiteService siteService;

    @Autowired
    public ActiviteService(ActiviteRepo activiteRepo, FacteurEmissionService facteurEmissionService, SiteService siteService) {
        this.activiteRepo = activiteRepo;
        this.facteurEmissionService = facteurEmissionService;
        this.siteService = siteService;
    }

    public Activite save(ActiviteCreateDTO activiteCreateDTO) {

        Activite activite = ActiviteMapper.toCreateEntity(activiteCreateDTO);

        Long idFacteur = activiteCreateDTO.getFacteurEmissionId();
        UUID idSite = activiteCreateDTO.getSiteId();

        FacteurEmission facteurEmission = facteurEmissionService
                .findById(idFacteur).orElseThrow(() -> new NotFoundException(ErrorCodes.FACTEUR_EMISSION_NOT_FOUND, ""));
        activite.setFacteurEmission(facteurEmission);

        Site site = siteService.getSiteById(idSite).orElseThrow(() -> new NotFoundException(ErrorCodes.SITE_NOT_FOUND, ""));
        activite.setSite(site);

        return activiteRepo.save(activite);
    }

    public Activite update(ActiviteDTO activiteDTO) {

        Activite activite = ActiviteMapper.toEntity(activiteDTO);

        Long idFacteur = activiteDTO.getFacteurEmissionId();
        UUID idSite = activiteDTO.getSiteId();

        FacteurEmission facteurEmission = facteurEmissionService
                .findById(idFacteur)
                .orElseThrow(() -> new NotFoundException(ErrorCodes.FACTEUR_EMISSION_NOT_FOUND, ""));
        activite.setFacteurEmission(facteurEmission);

        Site site = siteService.getSiteById(idSite).orElseThrow(() -> new NotFoundException(ErrorCodes.SITE_NOT_FOUND, ""));
        activite.setSite(site);

        return activiteRepo.save(activite);
    }

    public List<Activite> getAllActivites() {
        return activiteRepo.findAll();
    }

    public Optional<Activite> findById(UUID id) {
        return activiteRepo.findById(id);
    }

    public void deleteById(UUID id) {
        activiteRepo.deleteById(id);
    }
}
