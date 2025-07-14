package com.example.carbemi.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

@Entity
@Table(name="rapport_mensuel")
public class RapportMensuel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "mois",nullable = false)
    private LocalDate month;

    @ManyToOne
    @JoinColumn(name = "entreprise_id")
    private Entreprise entreprise;

    @Column(name = "total_co2", precision = 10, scale = 2)
    private BigDecimal totalCO2;

    public RapportMensuel() {}

    public RapportMensuel(Long id, LocalDate month, Entreprise entreprise, BigDecimal totalCO2) {
        this.id = id;
        this.month = month;
        this.entreprise = entreprise;
        this.totalCO2 = totalCO2;
    }

    public LocalDate getMonth() {
        return month;
    }

    public void setMonth(LocalDate month) {
        this.month = month;
    }

    public Entreprise getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(Entreprise entreprise) {
        this.entreprise = entreprise;
    }

    public BigDecimal getTotalCO2() {
        return totalCO2;
    }

    public void setTotalCO2(BigDecimal totalCO2) {
        this.totalCO2 = totalCO2;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
