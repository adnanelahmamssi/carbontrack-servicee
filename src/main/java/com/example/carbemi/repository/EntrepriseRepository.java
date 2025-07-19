package com.example.carbemi.repository;

import com.example.carbemi.entity.Entreprise;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntrepriseRepository extends JpaRepository<Entreprise, UUID> {}
