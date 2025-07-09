package com.example.carbemi.mapper;

import com.example.carbemi.dto.ActiviteDTO;
import com.example.carbemi.entity.Activite;
import com.example.carbemi.entity.FacteurEmission;
import com.example.carbemi.entity.Site;
import com.example.carbemi.enums.ActiviteType;

import java.util.stream.Collectors;

public class ActiviteMapper {
    public static ActiviteDTO toDTO(Activite activite) {
        ActiviteDTO dto = new ActiviteDTO();
        dto.setId(activite.getId());
        dto.setType(activite.getType() != null ? activite.getType().name() : null);
        dto.setUnite(activite.getUnite());
        dto.setValeur(activite.getValeur());
        dto.setDate(activite.getDate());
        if (activite.getSite() != null) {
            dto.setSiteId(activite.getSite().getId());
        }if (activite.getFacteurEmission() != null) {
            dto.setFacteurEmissionId(activite.getFacteurEmission().getId());
        }
        return dto;
    }

    public static Activite toEntity(ActiviteDTO dto) {
        Activite activite = new Activite();
        activite.setId(dto.getId());
        if (dto.getType() != null) {
            activite.setType(ActiviteType.valueOf(dto.getType()));
        }
        activite.setUnite(dto.getUnite());
        activite.setValeur(dto.getValeur());
        activite.setDate(dto.getDate());
        return activite;
    }


}
