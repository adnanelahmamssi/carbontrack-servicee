package com.example.carbemi.mapper;

import com.example.carbemi.dto.RapportMensuelCreateDTO;
import com.example.carbemi.dto.RapportMensuelDTO;
import com.example.carbemi.entity.Entreprise;
import com.example.carbemi.entity.RapportMensuel;

import java.time.format.DateTimeFormatter;

public class RapportMensuelMapper {
    public static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("yyyy-MM");

    public static RapportMensuelDTO toDTO(RapportMensuel r) {
        RapportMensuelDTO dto = new RapportMensuelDTO();
        dto.setId(r.getId());
        dto.setMonth(r.getMonth());
        dto.setYearMonth(DTF.format(r.getMonth()));
        dto.setTotalCO2(r.getTotalCO2());
        if (r.getEntreprise() != null) {
            dto.setEntrepriseId(r.getEntreprise().getId());
        }
        return dto;
    }

    public static RapportMensuel toCreateEntity(RapportMensuelCreateDTO dto, Entreprise entreprise) {
        RapportMensuel r = new RapportMensuel();
        r.setMonth(dto.getMonth());
        r.setTotalCO2(dto.getTotalCO2());
        r.setEntreprise(entreprise);
        return r;
    }

    public static RapportMensuel toEntity(RapportMensuelDTO dto, Entreprise entreprise) {
        RapportMensuel r = new RapportMensuel();
        r.setId(dto.getId());
        r.setMonth(dto.getMonth());
        r.setTotalCO2(dto.getTotalCO2());
        r.setEntreprise(entreprise);
        return r;
    }
}
