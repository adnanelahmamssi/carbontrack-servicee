package com.example.carbemi.repository;

import com.example.carbemi.entity.Entreprise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EntrepriseRepository extends JpaRepository<Entreprise, UUID> {
}
