package com.example.carbemi.repository;

import com.example.carbemi.entity.Activite;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActiviteRepo extends JpaRepository<Activite, UUID> {
  List<Activite> findByFacteurEmissionId(Long facteurEmissionId);

  List<Activite> findBySiteEntrepriseIdAndDateBetween(
      UUID entrepriseId, LocalDate debut, LocalDate fin);
}
