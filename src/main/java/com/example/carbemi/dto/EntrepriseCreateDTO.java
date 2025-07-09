package com.example.carbemi.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EntrepriseCreateDTO {

    @NotNull(message = "Le nom de l'entreprise est obligatoire")
    @NotBlank(message = "Le nom de l'entreprise est obligatoire")
    private String nom;

    public EntrepriseCreateDTO() {
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

}

