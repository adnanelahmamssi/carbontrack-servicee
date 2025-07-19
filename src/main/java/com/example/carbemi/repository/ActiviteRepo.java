package com.example.carbemi.repository;

import com.example.carbemi.entity.Activite;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActiviteRepo extends JpaRepository<Activite, UUID> {}
