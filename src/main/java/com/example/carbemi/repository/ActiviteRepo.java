package com.example.carbemi.repository;

import com.example.carbemi.entity.Activite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ActiviteRepo extends JpaRepository<Activite, UUID> {
}
