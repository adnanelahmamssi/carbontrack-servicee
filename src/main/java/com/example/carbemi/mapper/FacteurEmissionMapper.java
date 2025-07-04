package com.example.carbemi.mapper;

import com.example.carbemi.dto.FacteurEmissionCreateDTO;
import com.example.carbemi.dto.FacteurEmissionDTO;
import com.example.carbemi.entity.FacteurEmission;

public class FacteurEmissionMapper {

    public static FacteurEmissionDTO toDTO(FacteurEmission entity) {
        return new FacteurEmissionDTO(
                entity.getId(),
                entity.getNom(),
                entity.getSource(),
                entity.getUnite(),
                entity.getRatio()
        );
    }

    public static FacteurEmission toEntity(FacteurEmissionDTO dto) {
        return new FacteurEmission(
                dto.getId(),
                dto.getNom(),
                dto.getSource(),
                dto.getUnite(),
                dto.getRatio()
        );
    }

    public static FacteurEmission toCreateEntity(FacteurEmissionCreateDTO dto) {
        return new FacteurEmission(
                dto.getNom(),
                dto.getSource(),
                dto.getUnite(),
                dto.getRatio()
        );
    }
}
