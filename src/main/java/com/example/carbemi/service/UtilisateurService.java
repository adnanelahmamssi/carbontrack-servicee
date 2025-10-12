package com.example.carbemi.service;

import com.example.carbemi.entity.Utilisateur;
import com.example.carbemi.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;

    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    // 🔹 Créer un utilisateur
    public Utilisateur createUtilisateur(Utilisateur utilisateur) {
        if (utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
            throw new RuntimeException("Email déjà utilisé");
        }
        utilisateur.setId(UUID.randomUUID());
        return utilisateurRepository.save(utilisateur);
    }

    // 🔹 Récupérer tous les utilisateurs
    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    // 🔹 Récupérer un utilisateur par ID
    public Optional<Utilisateur> getUtilisateurById(UUID id) {
        return utilisateurRepository.findById(id);
    }

    // 🔹 Supprimer un utilisateur
    public void deleteUtilisateur(UUID id) {
        utilisateurRepository.deleteById(id);
    }
}
