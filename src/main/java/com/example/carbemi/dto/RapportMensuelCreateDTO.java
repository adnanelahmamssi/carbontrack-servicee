package com.example.carbemi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

public class RapportMensuelCreateDTO {
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate month;

    private UUID entrepriseId;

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
