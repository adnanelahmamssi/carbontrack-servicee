package com.example.carbemi.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "facemi", url = "${facemi.url}")
public interface FacteurEmissionClient {
  @GetMapping("/api/v1/facteurs/{id}/exists")
  Boolean existsById(@PathVariable("id") Long id);

  @GetMapping("/api/v1/facteurs/{id}")
  com.example.carbemi.client.dto.FacteurEmissionDTO getFacteurById(@PathVariable("id") Long id);
}
