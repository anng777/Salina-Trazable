package com.example.salinatrazable.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

import com.example.salinatrazable.domain.enums.TipoEvento;

/**
 * Evento registrado en la bitacora del sistema.
 * Permite reconstruir quien hizo que y cuando, y sustenta la trazabilidad.
 */
@Entity
@Table(name = "auditoria")
public class RegistroAuditoria {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Fecha y hora del evento. */
    @Column(nullable = false)
    private LocalDateTime fechaEvento;

    /** Tipo de evento registrado. */
    @Column(nullable = false)
    private TipoEvento tipoEvento;

    /** Descripcion del evento. */
    @Column(nullable = false, length = 250)
    private String descripcion;

    /** Usuario que ejecuto la accion. */
    @Column(nullable = false, length = 80)
    private String usuario;

    /** Entidad afectada por el evento. */
    @Column(nullable = false, length = 80)
    private String entidadAfectada;

    /** Identificador de la entidad afectada. */
    @Column(nullable = true)
    private Long referenciaId;

    /**
     * Constructor vacio requerido por JPA.
     */
    public RegistroAuditoria() {
    }

    /**
     * Crea un registro de auditoria con la fecha actual.
     *
     * @param tipoEvento tipo de evento
     * @param descripcion descripcion
     * @param usuario usuario responsable
     * @param entidadAfectada entidad afectada
     * @param referenciaId identificador de referencia
     */
    public RegistroAuditoria(final TipoEvento tipoEvento,
                             final String descripcion,
                             final String usuario,
                             final String entidadAfectada,
                             final Long referenciaId) {
        this.tipoEvento = tipoEvento;
        this.descripcion = descripcion;
        this.usuario = usuario;
        this.entidadAfectada = entidadAfectada;
        this.referenciaId = referenciaId;
        this.fechaEvento = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(final LocalDateTime fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(final TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(final String usuario) {
        this.usuario = usuario;
    }

    public String getEntidadAfectada() {
        return entidadAfectada;
    }

    public void setEntidadAfectada(final String entidadAfectada) {
        this.entidadAfectada = entidadAfectada;
    }

    public Long getReferenciaId() {
        return referenciaId;
    }

    public void setReferenciaId(final Long referenciaId) {
        this.referenciaId = referenciaId;
    }

}
