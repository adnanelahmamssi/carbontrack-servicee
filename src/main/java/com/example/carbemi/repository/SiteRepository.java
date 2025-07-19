package com.example.carbemi.repository;

import com.example.carbemi.entity.Site;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SiteRepository extends JpaRepository<Site, UUID> {}
