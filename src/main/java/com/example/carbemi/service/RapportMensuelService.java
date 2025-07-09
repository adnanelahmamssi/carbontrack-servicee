package com.example.carbemi.service;

import com.example.carbemi.dto.RapportMensuelCreateDTO;
import com.example.carbemi.dto.RapportMensuelDTO;
import com.example.carbemi.entity.Entreprise;
import com.example.carbemi.entity.RapportMensuel;
import com.example.carbemi.mapper.RapportMensuelMapper;
import com.example.carbemi.repository.RapportMensuelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RapportMensuelService {

    private final RapportMensuelRepository rapportMensuelRepository;
    private final EntrepriseService entrepriseService;

    public RapportMensuelService(RapportMensuelRepository repository, EntrepriseService entrepriseService) {
        this.rapportMensuelRepository = repository;
        this.entrepriseService = entrepriseService;
    }

    public RapportMensuel create(RapportMensuelCreateDTO dto) {
        Entreprise entreprise = entrepriseService.findById(dto.getEntrepriseId())
                .orElseThrow();
        RapportMensuel r = RapportMensuelMapper.toCreateEntity(dto, entreprise);
        return rapportMensuelRepository.save(r);
    }

    public List<RapportMensuel> getAll() {
        return rapportMensuelRepository.findAll();
    }

    public Optional<RapportMensuel> getById(Long id) {
        return rapportMensuelRepository.findById(id);
    }

    public RapportMensuel update(Long id, RapportMensuelDTO dto) {
        Entreprise entreprise = entrepriseService.findById(dto.getEntrepriseId())
                .orElseThrow();
        return rapportMensuelRepository.findById(id).map(r -> {
            RapportMensuel entity = RapportMensuelMapper.toEntity(dto, entreprise);
            return rapportMensuelRepository.save(entity);
        }).orElseThrow();
    }

    public void delete(Long id) {
        rapportMensuelRepository.deleteById(id);
    }
}
