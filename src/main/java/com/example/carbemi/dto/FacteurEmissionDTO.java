package com.example.carbemi.client.dto;

import java.math.BigDecimal;

public class FacteurEmissionDTO {
  private Long id;
  private String type;
  private String unite;
  private BigDecimal ratio;

  public FacteurEmissionDTO() {}

  public FacteurEmissionDTO(Long id, String type, String unite, BigDecimal ratio) {
    this.id = id;
    this.type = type;
    this.unite = unite;
    this.ratio = ratio;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getUnite() {
    return unite;
  }

  public void setUnite(String unite) {
    this.unite = unite;
  }

  public BigDecimal getRatio() {
    return ratio;
  }

  public void setRatio(BigDecimal ratio) {
    this.ratio = ratio;
  }
}
