package com.example.carbemi.dto;

import com.example.carbemi.enums.ActiviteType;
import java.math.BigDecimal;

public class SeuilAlerteCreateDTO {

  private ActiviteType scope;
  private BigDecimal seuil;

  // Getters & setters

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
