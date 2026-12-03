package com.example.salinatrazable.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

import com.example.salinatrazable.domain.enums.EstadoCertificado;

/**
 * Certificado de calidad gourmet otorgado a un lote.
 * La relacion con el lote es uno a uno y lo emite una entidad certificadora.
 */
@Entity
@Table(name = "certificados")
public class CertificadoGourmet {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Numero unico del certificado. */
    @Column(nullable = false, length = 40, unique = true)
    private String numeroCertificado;

    /** Entidad que emitio el certificado. */
    @Column(nullable = false, length = 120)
    private String entidadCertificadora;

    /** Fecha de emision del certificado. */
    @Column(nullable = false)
    private LocalDate fechaEmision;

    /** Fecha de vencimiento del certificado. */
    @Column(nullable = false)
    private LocalDate fechaVencimiento;

    /** Puntaje obtenido en la evaluacion (0 a 100). */
    @Column(nullable = false)
    private Double puntaje;

    /** Vigencia del certificado. */
    @Column(nullable = false)
    private EstadoCertificado estado;

    /** Lote certificado. */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", unique = true, nullable = false)
    private LoteSalArtesanal lote;

    /**
     * Constructor vacio requerido por JPA.
     */
    public CertificadoGourmet() {
    }

    /**
     * Emite un certificado vigente para un lote.
     *
     * @param numeroCertificado numero del certificado
     * @param entidadCertificadora entidad que certifica
     * @param fechaEmision fecha de emision
     * @param fechaVencimiento fecha de vencimiento
     * @param puntaje puntaje obtenido
     */
    public CertificadoGourmet(final String numeroCertificado,
                              final String entidadCertificadora,
                              final LocalDate fechaEmision,
                              final LocalDate fechaVencimiento,
                              final Double puntaje) {
        this.numeroCertificado = numeroCertificado;
        this.entidadCertificadora = entidadCertificadora;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.puntaje = puntaje;
        this.estado = EstadoCertificado.VIGENTE;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getNumeroCertificado() {
        return numeroCertificado;
    }

    public void setNumeroCertificado(final String numeroCertificado) {
        this.numeroCertificado = numeroCertificado;
    }

    public String getEntidadCertificadora() {
        return entidadCertificadora;
    }

    public void setEntidadCertificadora(final String entidadCertificadora) {
        this.entidadCertificadora = entidadCertificadora;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(final LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(final LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Double getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(final Double puntaje) {
        this.puntaje = puntaje;
    }

    public EstadoCertificado getEstado() {
        return estado;
    }

    public void setEstado(final EstadoCertificado estado) {
        this.estado = estado;
    }

    public LoteSalArtesanal getLote() {
        return lote;
    }

    public void setLote(final LoteSalArtesanal lote) {
        this.lote = lote;
    }

    public boolean estaVigente(final LocalDate fechaConsulta) {
        return this.estado == EstadoCertificado.VIGENTE
                && !fechaConsulta.isAfter(this.fechaVencimiento);
    }

}
