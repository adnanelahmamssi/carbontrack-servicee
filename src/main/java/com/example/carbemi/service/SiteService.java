package com.example.carbemi.service;



import com.example.carbemi.dto.SiteCreateDTO;
import com.example.carbemi.exception.ServiceException;
import com.example.carbemi.mapper.SiteMapper;
import com.example.carbemi.dto.SiteDTO;
import com.example.carbemi.entity.Entreprise;
import com.example.carbemi.entity.Site;
import org.springframework.stereotype.Service;
import com.example.carbemi.repository.EntrepriseRepository;
import com.example.carbemi.repository.SiteRepository;

import java.util.*;

@Service
public class SiteService {

    private final SiteRepository siteRepository;
    private final EntrepriseService entrepriseService; // TODO on ne travaille pas avec enterpriseRepository parceque chacun sa responsabilité

    public SiteService(SiteRepository siteRepository, EntrepriseService entrepriseService) {
        this.siteRepository = siteRepository;
        this.entrepriseService = entrepriseService;
    }

    public Site createSite(SiteCreateDTO dto) {
        Entreprise entreprise = entrepriseService.findById(dto.getEntrepriseId())
                .orElseThrow();

        int size = entreprise.getSites().size();

        if( size>3 ){
            throw new ServiceException("MAX_SITES_ATTEINT","Nombre de sites maximal atteint");
        }
        Site site = SiteMapper.toCreateEntity(dto, entreprise);
        return siteRepository.save(site);
    }

    public List<Site> getAllSites() {
        return siteRepository.findAll();
    }

    public Optional<Site> getSiteById(UUID id) {
        return siteRepository.findById(id);
    }


    public Site updateSite(UUID id, SiteDTO dto) {
        Entreprise entreprise = entrepriseService.findById(dto.getEntrepriseId())
                .orElseThrow();

        return siteRepository.findById(id).map(site -> {
            Site entity = SiteMapper.toEntity(dto, entreprise);
            return siteRepository.save(entity);
        }).orElseThrow();
    }

    public void deleteSite(UUID id) {
        siteRepository.deleteById(id);
    }
}
