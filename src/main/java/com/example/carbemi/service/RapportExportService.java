package com.example.carbemi.service;

import com.example.carbemi.entity.RapportMensuel;
import com.example.carbemi.repository.RapportMensuelRepository;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

@Service
public class RapportExportService {

  private final RapportMensuelRepository rapportRepository;

  public RapportExportService(RapportMensuelRepository rapportRepository) {
    this.rapportRepository = rapportRepository;
  }

  public byte[] exporterRapportMensuel(Long id) throws JRException {
    RapportMensuel rapport =
        rapportRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Rapport introuvable"));

    // Charger le template Jasper
    InputStream templateStream = getClass().getResourceAsStream("/templates/rapport_mensuel.jrxml");
    JasperReport jasperReport = JasperCompileManager.compileReport(templateStream);

    // Paramètres envoyés au template
    Map<String, Object> params = new HashMap<>();
    params.put("mois", rapport.getMonth().toString());
    params.put("entrepriseNom", rapport.getEntreprise().getNom());
    params.put("totalCO2", rapport.getTotalCO2().toString());

    // Jasper nécessite une datasource, même si un seul objet
    JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(List.of(rapport));

    // Remplir le rapport
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);

    // Exporter en PDF
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }
}
