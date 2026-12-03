package com.example.salinatrazable.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.salinatrazable.domain.enums.NivelCalidad;

/**
 * Control de calidad aplicado a un lote de sal.
 * Mide humedad e impurezas y asigna un nivel de calidad al lote.
 */
@Entity
@Table(name = "controles_calidad")
public class ControlCalidad {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Fecha del control de calidad. */
    @Column(nullable = false)
    private LocalDate fechaControl;

    /** Porcentaje de humedad medido. */
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal humedadPorcentaje;

    /** Porcentaje de impurezas medido. */
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal impurezasPorcentaje;

    /** Nivel de calidad asignado. */
    @Column(nullable = false)
    private NivelCalidad nivel;

    /** Observacion del inspector (opcional). */
    @Column(nullable = true, length = 200)
    private String observacion;

    /** Lote evaluado. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = false)
    private LoteSalArtesanal lote;

    /**
     * Constructor vacio requerido por JPA.
     */
    public ControlCalidad() {
    }

    /**
     * Registra un control de calidad.
     *
     * @param fechaControl fecha del control
     * @param humedadPorcentaje porcentaje de humedad
     * @param impurezasPorcentaje porcentaje de impurezas
     * @param nivel nivel de calidad
     */
    public ControlCalidad(final LocalDate fechaControl,
                          final BigDecimal humedadPorcentaje,
                          final BigDecimal impurezasPorcentaje,
                          final NivelCalidad nivel) {
        this.fechaControl = fechaControl;
        this.humedadPorcentaje = humedadPorcentaje;
        this.impurezasPorcentaje = impurezasPorcentaje;
        this.nivel = nivel;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public LocalDate getFechaControl() {
        return fechaControl;
    }

    public void setFechaControl(final LocalDate fechaControl) {
        this.fechaControl = fechaControl;
    }

    public BigDecimal getHumedadPorcentaje() {
        return humedadPorcentaje;
    }

    public void setHumedadPorcentaje(final BigDecimal humedadPorcentaje) {
        this.humedadPorcentaje = humedadPorcentaje;
    }

    public BigDecimal getImpurezasPorcentaje() {
        return impurezasPorcentaje;
    }

    public void setImpurezasPorcentaje(final BigDecimal impurezasPorcentaje) {
        this.impurezasPorcentaje = impurezasPorcentaje;
    }

    public NivelCalidad getNivel() {
        return nivel;
    }

    public void setNivel(final NivelCalidad nivel) {
        this.nivel = nivel;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(final String observacion) {
        this.observacion = observacion;
    }

    public LoteSalArtesanal getLote() {
        return lote;
    }

    public void setLote(final LoteSalArtesanal lote) {
        this.lote = lote;
    }

}
