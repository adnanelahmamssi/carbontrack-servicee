package com.example.carbemi.controller;

import com.example.carbemi.service.RapportExportService;
import net.sf.jasperreports.engine.JRException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/rapports")
public class RapportMensuelExportController {

  private final RapportExportService exportService;

  public RapportMensuelExportController(RapportExportService exportService) {
    this.exportService = exportService;
  }

  @GetMapping("/{id}/export")
  public ResponseEntity<byte[]> exportRapportMensuel(@PathVariable Long id) throws JRException {
    byte[] pdf = exportService.exporterRapportMensuel(id);

    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=rapport_mensuel.pdf")
        .contentType(MediaType.APPLICATION_PDF)
        .body(pdf);
  }
}
