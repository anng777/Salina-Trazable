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

import java.time.LocalDateTime;

import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.domain.enums.ResultadoVerificacion;

/**
 * Consulta realizada por un consumidor sobre un sello QR.
 * Registra el canal, la IP y el resultado de la verificacion para auditoria.
 */
@Entity
@Table(name = "verificaciones")
public class VerificacionConsumidor {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Fecha y hora de la verificacion. */
    @Column(nullable = false)
    private LocalDateTime fechaVerificacion;

    /** Canal desde el que se verifico. */
    @Column(nullable = false)
    private CanalVerificacion canal;

    /** Direccion IP de origen (opcional). */
    @Column(nullable = true, length = 45)
    private String direccionIp;

    /** Resultado de la verificacion. */
    @Column(nullable = false)
    private ResultadoVerificacion resultado;

    /** Observacion adicional (opcional). */
    @Column(nullable = true, length = 200)
    private String observacion;

    /** Sello verificado. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sello_id", nullable = false)
    private SelloSeguridadQR sello;

    /**
     * Constructor vacio requerido por JPA.
     */
    public VerificacionConsumidor() {
    }

    /**
     * Registra una verificacion.
     *
     * @param canal canal de verificacion
     * @param direccionIp IP de origen
     * @param resultado resultado obtenido
     * @param observacion observacion
     */
    public VerificacionConsumidor(final CanalVerificacion canal,
                                  final String direccionIp,
                                  final ResultadoVerificacion resultado,
                                  final String observacion) {
        this.canal = canal;
        this.direccionIp = direccionIp;
        this.resultado = resultado;
        this.observacion = observacion;
        this.fechaVerificacion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaVerificacion() {
        return fechaVerificacion;
    }

    public void setFechaVerificacion(final LocalDateTime fechaVerificacion) {
        this.fechaVerificacion = fechaVerificacion;
    }

    public CanalVerificacion getCanal() {
        return canal;
    }

    public void setCanal(final CanalVerificacion canal) {
        this.canal = canal;
    }

    public String getDireccionIp() {
        return direccionIp;
    }

    public void setDireccionIp(final String direccionIp) {
        this.direccionIp = direccionIp;
    }

    public ResultadoVerificacion getResultado() {
        return resultado;
    }

    public void setResultado(final ResultadoVerificacion resultado) {
        this.resultado = resultado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(final String observacion) {
        this.observacion = observacion;
    }

    public SelloSeguridadQR getSello() {
        return sello;
    }

    public void setSello(final SelloSeguridadQR sello) {
        this.sello = sello;
    }

}
