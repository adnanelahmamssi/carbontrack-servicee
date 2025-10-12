package com.example.carbemi.entity;

import com.example.carbemi.enums.ActiviteType;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "seuil_alerte")
public class SeuilAlerte {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;

  @Enumerated(EnumType.STRING)
  @Column(name = "scope", nullable = false)
  private ActiviteType scope;

  @Column(name = "seuil", precision = 10, scale = 2, nullable = false)
  private BigDecimal seuil;

  public SeuilAlerte() {}

  public SeuilAlerte(BigDecimal seuil, ActiviteType scope) {
    this.seuil = seuil;
    this.scope = scope;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public ActiviteType getScope() {
    return scope;
  }

  public void setScope(ActiviteType scope) {
    this.scope = scope;
  }

  public BigDecimal getSeuil() {
    return seuil;
  }

  public void setSeuil(BigDecimal seuil) {
    this.seuil = seuil;
  }
}
