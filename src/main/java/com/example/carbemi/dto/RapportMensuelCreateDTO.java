package com.example.carbemi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

public class RapportMensuelCreateDTO {

    @NotNull(message = "Le mois est obligatoire")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate month;


    @NotNull(message = "L'identifiant de l'entreprise est obligatoire")
    private UUID entrepriseId;


    @NotNull(message = "Le total CO2 est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le total CO2 doit être supérieur à 0")
    private BigDecimal totalCO2;

    public RapportMensuelCreateDTO(LocalDate month, UUID entrepriseId, BigDecimal totalCO2) {
        this.month = month;
        this.entrepriseId = entrepriseId;
        this.totalCO2 = totalCO2;
    }
    public RapportMensuelCreateDTO() {
    }

    public LocalDate getMonth() {
        return month;
    }

    public void setMonth(LocalDate month) {
        this.month = month;
    }

    public UUID getEntrepriseId() {
        return entrepriseId;
    }

    public void setEntrepriseId(UUID entrepriseId) {
        this.entrepriseId = entrepriseId;
    }

    public BigDecimal getTotalCO2() {
        return totalCO2;
    }

    public void setTotalCO2(BigDecimal totalCO2) {
        this.totalCO2 = totalCO2;
    }
}
