package com.example.carbemi.dto;

import com.example.carbemi.entity.Entreprise;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class RapportMensuelDTO {

    private Long id;

    private LocalDate month;

    private String  yearMonth;

    private UUID entrepriseId;

    private BigDecimal totalCO2;

    public RapportMensuelDTO(Long id, LocalDate month, UUID entrepriseId, BigDecimal totalCO2) {
        this.id = id;
        this.month = month;
        this.entrepriseId = entrepriseId;
        this.totalCO2 = totalCO2;
    }
 public RapportMensuelDTO() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getYearMonth() {
        return yearMonth;
    }

    public void setYearMonth(String yearMonth) {
        this.yearMonth = yearMonth;
    }
}
