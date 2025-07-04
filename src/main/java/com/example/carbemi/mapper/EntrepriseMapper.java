package com.example.carbemi.mapper;




import com.example.carbemi.dto.EntrepriseCreateDTO;
import com.example.carbemi.entity.Entreprise;
import com.example.carbemi.dto.EntrepriseDTO;

import java.util.stream.Collectors;

public class EntrepriseMapper {

    public static EntrepriseDTO toDTO(Entreprise e) {
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setId(e.getId());
        dto.setNom(e.getNom());
        if (e.getSites() != null) {
            dto.setSites(e.getSites().stream()
                    .map(SiteMapper::toDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }
    public static Entreprise toEntity(EntrepriseDTO dto) {
        Entreprise e = new Entreprise();
        e.setId(dto.getId());
        e.setNom(dto.getNom());
        return e;
    }

    public static Entreprise toCreateEntity(EntrepriseCreateDTO dto) {
        Entreprise e = new Entreprise();
        e.setNom(dto.getNom());
        return e;
    }
}

