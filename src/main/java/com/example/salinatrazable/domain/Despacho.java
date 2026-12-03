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

import com.example.salinatrazable.domain.enums.EstadoDespacho;

/**
 * Despacho que entrega sellos o productos al cliente.
 * Se crea al atender un pedido y controla la fecha de entrega.
 */
@Entity
@Table(name = "despachos")
public class Despacho {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Numero de guia de remision (Singleton). */
    @Column(nullable = false, length = 40, unique = true)
    private String numeroGuia;

    /** Fecha programada de entrega. */
    @Column(nullable = false)
    private LocalDate fechaProgramada;

    /** Fecha real de entrega (opcional). */
    @Column(nullable = true)
    private LocalDate fechaEntrega;

    /** Estado del despacho. */
    @Column(nullable = false)
    private EstadoDespacho estado;

    /** Direccion de entrega. */
    @Column(nullable = false, length = 200)
    private String direccionDestino;

    /** Pedido despachado. */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", unique = true, nullable = false)
    private PedidoSello pedido;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Despacho() {
    }

    /**
     * Programa un despacho para dentro de tres dias.
     *
     * @param numeroGuia numero de guia
     * @param direccionDestino direccion de entrega
     */
    public Despacho(final String numeroGuia, final String direccionDestino) {
        this.numeroGuia = numeroGuia;
        this.direccionDestino = direccionDestino;
        this.estado = EstadoDespacho.PROGRAMADO;
        this.fechaProgramada = LocalDate.now().plusDays(3);
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public void setNumeroGuia(final String numeroGuia) {
        this.numeroGuia = numeroGuia;
    }

    public LocalDate getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(final LocalDate fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(final LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public EstadoDespacho getEstado() {
        return estado;
    }

    public void setEstado(final EstadoDespacho estado) {
        this.estado = estado;
    }

    public String getDireccionDestino() {
        return direccionDestino;
    }

    public void setDireccionDestino(final String direccionDestino) {
        this.direccionDestino = direccionDestino;
    }

    public PedidoSello getPedido() {
        return pedido;
    }

    public void setPedido(final PedidoSello pedido) {
        this.pedido = pedido;
    }

    public void marcarEnTransito() {
        this.estado = EstadoDespacho.EN_TRANSITO;
    }

    public void confirmarEntrega(final LocalDate fecha) {
        this.estado = EstadoDespacho.ENTREGADO;
        this.fechaEntrega = fecha;
    }

}
