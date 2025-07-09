package com.example.carbemi.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;


public class SiteCreateDTO {

    @NotBlank(message = "Le nom du site est obligatoire")
    @NotNull(message = "Le nom du site est obligatoire")
    private String nom;
    @NotBlank(message = "L'adresse est obligatoire")
    @NotNull(message = "L'adresse est obligatoire")
    private String adresse;

    @NotNull(message = "L'identifiant de l'entreprise est obligatoire")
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

