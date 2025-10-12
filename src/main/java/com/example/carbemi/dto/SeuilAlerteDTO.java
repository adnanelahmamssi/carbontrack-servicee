package com.example.carbemi.dto;

import com.example.carbemi.enums.ActiviteType;
import java.math.BigDecimal;

public class SeuilAlerteDTO {

  private Long id;
  private ActiviteType scope;
  private BigDecimal seuil;

  // Getters & setters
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
