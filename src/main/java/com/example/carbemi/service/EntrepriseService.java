package com.example.carbemi.service;


import com.example.carbemi.entity.Entreprise;
import org.springframework.stereotype.Service;
import com.example.carbemi.repository.EntrepriseRepository;

import java.util.*;

@Service
public class EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;

    public EntrepriseService(EntrepriseRepository entrepriseRepository) {
        this.entrepriseRepository = entrepriseRepository;
    }

    public Entreprise save(Entreprise entreprise) {
        return entrepriseRepository.save(entreprise);
    }

    public List<Entreprise> getAllEntreprises() {
        return entrepriseRepository.findAll();
    }

    public Optional<Entreprise> findById(UUID id) {
        return entrepriseRepository.findById(id);
    }

    public void deleteById(UUID id) {
        entrepriseRepository.deleteById(id);
    }
}

