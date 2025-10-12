package com.example.carbemi.entity;

import com.example.carbemi.enums.Role;
import jakarta.persistence.*;

import java.util.UUID;

    @Entity
    @Table(name = "utilisateur")
    public class Utilisateur {
        @Id
        private UUID id;
        @Column(unique = true, nullable = false)
        private String email;
        @Column(nullable = false)
        private String motDePasse;
        @Enumerated(EnumType.STRING)
        private Role role;
        @ManyToOne
        private Entreprise entreprise;

        public Utilisateur(Entreprise entreprise, Role role, String motDePasse, String email, UUID id) {
            this.entreprise = entreprise;
            this.role = role;
            this.motDePasse = motDePasse;
            this.email = email;
            this.id = id;
        }

        public Utilisateur() {
        }

        public UUID getId() {
            return id;
        }

        public void setId(UUID id) {
            this.id = id;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getMotDePasse() {
            return motDePasse;
        }

        public void setMotDePasse(String motDePasse) {
            this.motDePasse = motDePasse;
        }

        public Role getRole() {
            return role;
        }

        public void setRole(Role role) {
            this.role = role;
        }

        public Entreprise getEntreprise() {
            return entreprise;
        }

        public void setEntreprise(Entreprise entreprise) {
            this.entreprise = entreprise;
        }
    }


