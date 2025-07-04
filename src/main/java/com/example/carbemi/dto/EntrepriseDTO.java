package com.example.carbemi.dto;


import java.util.List;
import java.util.UUID;


public class EntrepriseDTO {

    private UUID id;
    private String nom;
    private List<SiteDTO> sites;

    public EntrepriseDTO() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<SiteDTO> getSites() {
        return sites;
    }

    public void setSites(List<SiteDTO> sites) {
        this.sites = sites;
    }
}

