package com.example.carbemi.dto;

import java.math.BigDecimal;

public class FacteurEmissionDTO {
    private Long id;
    private String nom;
    private String source;
    private String unite;
    private BigDecimal ratio;

    public FacteurEmissionDTO() {}

    public FacteurEmissionDTO(Long id, String nom, String source, String unite, BigDecimal ratio) {
        this.id = id;
        this.nom = nom;
        this.source = source;
        this.unite = unite;
        this.ratio = ratio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public BigDecimal getRatio() {
        return ratio;
    }

    public void setRatio(BigDecimal ratio) {
        this.ratio = ratio;
    }
}
