package com.example.carbemi.entity;

import com.example.carbemi.enums.ActiviteType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "activite")
public class Activite {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    @Enumerated(EnumType.STRING)
    private ActiviteType type;
    private String unite;
    private BigDecimal valeur;
    private LocalDate date;
    @ManyToOne
    @JoinColumn(name = "site_id")
    private Site site;
    @ManyToOne
    @JoinColumn(name = "facteur_emission_id")
    private FacteurEmission facteurEmission;

    public Activite() {
    }

    public Activite(UUID id, ActiviteType type, String unite, BigDecimal valeur, LocalDate localDate, Site site, FacteurEmission facteurEmission) {
        this.id = id;
        this.type = type;
        this.unite = unite;
        this.valeur = valeur;
        this.date = localDate;
        this.site = site;
        this.facteurEmission = facteurEmission;
    }

    public FacteurEmission getFacteurEmission() {
        return facteurEmission;
    }

    public void setFacteurEmission(FacteurEmission facteurEmission) {
        this.facteurEmission = facteurEmission;
    }

    public Site getSite() {
        return site;
    }

    public void setSite(Site site) {
        this.site = site;
    }

    public ActiviteType getType() {
        return type;
    }

    public void setType(ActiviteType type) {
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

    public void setDate(LocalDate localDate) {
        date = localDate;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}
