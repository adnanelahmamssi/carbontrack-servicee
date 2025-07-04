package com.example.carbemi.service;

import com.example.carbemi.entity.FacteurEmission;
import com.example.carbemi.repository.FacteurEmissionRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacteurEmissionService {

    private final FacteurEmissionRepo repo;

    public FacteurEmissionService(FacteurEmissionRepo repo) {
        this.repo = repo;
    }

    public List<FacteurEmission> findAll(){
        return repo.findAll();
    }
    public Optional<FacteurEmission> findById(Long id) {
        return repo.findById(id);
    }
    public FacteurEmission save(FacteurEmission entity) {
        return repo.save(entity);
    }
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
