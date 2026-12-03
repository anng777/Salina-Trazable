package com.example.salinatrazable.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.salinatrazable.domain.enums.EstadoPedido;

/**
 * Pedido de sellos QR solicitado por un cliente.
 * Se compone de varios detalles y, una vez atendido, genera un despacho.
 */
@Entity
@Table(name = "pedidos")
public class PedidoSello {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Numero unico del pedido (Singleton). */
    @Column(nullable = false, length = 40, unique = true)
    private String numeroPedido;

    /** Fecha de solicitud del pedido. */
    @Column(nullable = false)
    private LocalDate fechaSolicitud;

    /** Estado actual del pedido. */
    @Column(nullable = false)
    private EstadoPedido estado;

    /** Importe total del pedido en soles. */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    /** Observacion del cliente (opcional). */
    @Column(nullable = true, length = 200)
    private String observacion;

    /** Cliente que realiza el pedido. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    /** Lineas del pedido (composicion). */
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetallePedido> detalles = new ArrayList<>();

    /** Despacho generado al atender el pedido. */
    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private Despacho despacho;

    /**
     * Constructor vacio requerido por JPA.
     */
    public PedidoSello() {
    }

    /**
     * Registra un pedido en estado SOLICITADO.
     *
     * @param numeroPedido numero unico del pedido
     * @param fechaSolicitud fecha de solicitud
     */
    public PedidoSello(final String numeroPedido, final LocalDate fechaSolicitud) {
        this.numeroPedido = numeroPedido;
        this.fechaSolicitud = fechaSolicitud;
        this.estado = EstadoPedido.SOLICITADO;
        this.total = BigDecimal.ZERO;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(final String numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(final LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(final EstadoPedido estado) {
        this.estado = estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(final BigDecimal total) {
        this.total = total;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(final String observacion) {
        this.observacion = observacion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(final Cliente cliente) {
        this.cliente = cliente;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(final List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    public Despacho getDespacho() {
        return despacho;
    }

    public void setDespacho(final Despacho despacho) {
        this.despacho = despacho;
    }

    public void agregarDetalle(final DetallePedido detalle) {
        detalles.add(detalle);
        detalle.setPedido(this);
        recalcularTotal();
    }

    public void recalcularTotal() {
        this.total = detalles.stream()
                .map(DetallePedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void cambiarEstado(final EstadoPedido nuevoEstado) {
        this.estado = nuevoEstado;
    }

}
