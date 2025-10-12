package com.example.carbemi.repository;

import com.example.carbemi.entity.SeuilAlerte;
import com.example.carbemi.enums.ActiviteType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeuilAlerteRepository extends JpaRepository<SeuilAlerte, Long> {
  List<SeuilAlerte> findByScope(ActiviteType scope);
  //SPRING EXPRESSION LANGUAGE
}
