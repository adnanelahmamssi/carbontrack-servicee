package com.example.carbemi.dto;


import java.util.UUID;


public class SiteCreateDTO {

    private String nom;
    private String adresse;
    private UUID entrepriseId;

    public SiteCreateDTO() {
    }


    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public UUID getEntrepriseId() {
        return entrepriseId;
    }

    public void setEntrepriseId(UUID entrepriseId) {
        this.entrepriseId = entrepriseId;
    }
}

