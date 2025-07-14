package com.example.carbemi.dto;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class ActiviteCreateDTO {
    private String type;
    private String unite;
    private BigDecimal valeur;
    private LocalDate date;
    private UUID siteId;
    private Long facteurEmissionId;

    public ActiviteCreateDTO() {
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public BigDecimal getValeur() {
        return valeur;
    }

    public void setValeur(BigDecimal valeur) {
        this.valeur = valeur;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public UUID getSiteId() {
        return siteId;
    }

    public void setSiteId(UUID siteId) {
        this.siteId = siteId;
    }

    public long getFacteurEmissionId() {
        return facteurEmissionId;
    }

    public void setFacteurEmissionId(Long facteurEmissionId) {
        this.facteurEmissionId = facteurEmissionId;
    }
}
