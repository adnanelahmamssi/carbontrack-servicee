package com.example.carbemi.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class ActiviteDTO {

    private UUID id;

    @NotBlank(message = "Le type est obligatoire")
    private String type;

    @NotBlank(message = "L'unité est obligatoire")
    private String unite;

    @NotNull(message = "La valeur est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "La valeur doit être positive")
    private BigDecimal valeur;

    @NotNull(message = "La date est obligatoire")
    @PastOrPresent(message = "La date ne peut pas être dans le futur")
    private LocalDate date;

    @NotNull(message = "L'identifiant du site est obligatoire")
    private UUID siteId;

    @NotNull(message = "L'identifiant du facteur d'émission est obligatoire")
    private Long facteurEmissionId;

    public ActiviteDTO() {}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public Long getFacteurEmissionId() {
        return facteurEmissionId;
    }

    public void setFacteurEmissionId(Long facteurEmissionId) {
        this.facteurEmissionId = facteurEmissionId;
    }
}
