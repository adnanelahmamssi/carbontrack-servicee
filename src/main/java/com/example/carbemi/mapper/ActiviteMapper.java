package com.example.carbemi.mapper;

import com.example.carbemi.dto.ActiviteCreateDTO;
import com.example.carbemi.dto.ActiviteDTO;
import com.example.carbemi.entity.Activite;
import com.example.carbemi.enums.ActiviteType;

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
        }
        if (activite.getFacteurEmission() != null) {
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

    public static Activite toCreateEntity(ActiviteCreateDTO dto) {
        Activite activite = new Activite();
        if (dto.getType() != null) {
            activite.setType(ActiviteType.valueOf(dto.getType()));
        }
        activite.setUnite(dto.getUnite());
        activite.setValeur(dto.getValeur());
        activite.setDate(dto.getDate());
        return activite;
    }


}
