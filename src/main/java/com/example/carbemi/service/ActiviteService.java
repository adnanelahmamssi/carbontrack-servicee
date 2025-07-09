package com.example.carbemi.service;

import com.example.carbemi.dto.ActiviteDTO;
import com.example.carbemi.entity.Activite;
import com.example.carbemi.entity.Entreprise;
import com.example.carbemi.entity.FacteurEmission;
import com.example.carbemi.entity.Site;
import com.example.carbemi.mapper.ActiviteMapper;
import com.example.carbemi.repository.ActiviteRepo;
import com.example.carbemi.repository.FacteurEmissionRepo;
import com.example.carbemi.repository.SiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Service
public class ActiviteService {
    private final ActiviteRepo activiteRepo;


    @Autowired
    public ActiviteService(ActiviteRepo activiteRepo) {
        this.activiteRepo = activiteRepo;
    }
    public Activite save(Activite activite) {
        return activiteRepo.save(activite);
    }

    public List<Activite> getAllActivites() {
        return activiteRepo.findAll();
    }

    public Optional<Activite> findById(UUID id) {
        return activiteRepo.findById(id);
    }

    public void deleteById(UUID id) {
        activiteRepo.deleteById(id);
    }
}
