package com.example.carbemi.mapper;

import com.example.carbemi.dto.SeuilAlerteCreateDTO;
import com.example.carbemi.dto.SeuilAlerteDTO;
import com.example.carbemi.entity.SeuilAlerte;

public class SeuilAlerteMapper {
  public static SeuilAlerteDTO toDTO(SeuilAlerte seuilAlerte) {
    SeuilAlerteDTO dto = new SeuilAlerteDTO();
    dto.setId(seuilAlerte.getId());
    dto.setSeuil(seuilAlerte.getSeuil());
    dto.setScope(seuilAlerte.getScope());
    return dto;
  }

  public static SeuilAlerte toEntity(SeuilAlerteDTO dto) {
    SeuilAlerte seuilAlerte = new SeuilAlerte();
    seuilAlerte.setId(dto.getId());
    seuilAlerte.setSeuil(dto.getSeuil());
    seuilAlerte.setScope(dto.getScope());
    return seuilAlerte;
  }

  public static SeuilAlerte toCreateEntity(SeuilAlerteCreateDTO dto) {
    SeuilAlerte seuilAlerte = new SeuilAlerte();
    seuilAlerte.setSeuil(dto.getSeuil());
    seuilAlerte.setScope(dto.getScope());
    return seuilAlerte;
  }
}
