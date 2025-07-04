package com.example.carbemi.mapper;


import com.example.carbemi.dto.SiteCreateDTO;
import com.example.carbemi.dto.SiteDTO;
import com.example.carbemi.entity.Entreprise;
import com.example.carbemi.entity.Site;

import java.util.UUID;


public class SiteMapper {

    public static SiteDTO toDTO(Site s) {
        SiteDTO dto = new SiteDTO();
        dto.setId(s.getId());
        dto.setNom(s.getNom());
        dto.setAdresse(s.getAdresse());
        if (s.getEntreprise() != null) {
            dto.setEntrepriseId(s.getEntreprise().getId());
        }
        return dto;
    }

    public static Site toEntity(SiteDTO dto, Entreprise entreprise) {
        Site site = new Site();
        site.setId(dto.getId());
        site.setNom(dto.getNom());
        site.setAdresse(dto.getAdresse());
        site.setEntreprise(entreprise); // add foreign key to site
        return site;
    }

    public static Site toCreateEntity(SiteCreateDTO dto, Entreprise entreprise) {
        Site site = new Site();
        site.setNom(dto.getNom());
        site.setAdresse(dto.getAdresse());
        site.setEntreprise(entreprise);
        return site;
    }
}


