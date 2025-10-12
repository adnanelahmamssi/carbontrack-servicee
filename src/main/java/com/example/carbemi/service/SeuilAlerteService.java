package com.example.carbemi.service;

import com.example.carbemi.entity.SeuilAlerte;
import com.example.carbemi.repository.SeuilAlerteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SeuilAlerteService {
  private final SeuilAlerteRepository seuilAlerteRepository;

  @Autowired
  public SeuilAlerteService(SeuilAlerteRepository seuilAlerteRepository) {
    this.seuilAlerteRepository = seuilAlerteRepository;
  }

  public List<SeuilAlerte> findAll() {
    return seuilAlerteRepository.findAll();
  }

  public SeuilAlerte findById(Long id) {
    return seuilAlerteRepository.findById(id).orElse(null);
  }

  public SeuilAlerte create(SeuilAlerte seuilAlerte) {
    return seuilAlerteRepository.save(seuilAlerte);
  }

  public void delete(SeuilAlerte seuilAlerte) {
    seuilAlerteRepository.delete(seuilAlerte);
  }

  public SeuilAlerte update(Long id, SeuilAlerte updated) {
    SeuilAlerte existing = findById(id);
    existing.setSeuil(updated.getSeuil());
    existing.setScope(updated.getScope());
    return seuilAlerteRepository.save(existing);
  }
}
