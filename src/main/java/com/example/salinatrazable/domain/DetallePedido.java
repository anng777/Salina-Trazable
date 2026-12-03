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

import com.example.salinatrazable.domain.enums.TipoSello;

/**
 * Linea de un pedido de sellos.
 * Registra el tipo de sello, la cantidad y el precio unitario aplicado.
 */
@Entity
@Table(name = "pedidos_detalle")
public class DetallePedido {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Cantidad de sellos solicitados. */
    @Column(nullable = false)
    private Integer cantidad;

    /** Precio unitario aplicado por la estrategia. */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    /** Subtotal de la linea (cantidad por precio). */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    /** Tipo de sello solicitado. */
    @Column(nullable = false)
    private TipoSello tipoSello;

    /** Pedido al que pertenece la linea. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false)
    private PedidoSello pedido;

    /**
     * Constructor vacio requerido por JPA.
     */
    public DetallePedido() {
    }

    /**
     * Crea una linea de pedido calculando el subtotal.
     *
     * @param tipoSello tipo de sello
     * @param cantidad cantidad solicitada
     * @param precioUnitario precio unitario
     */
    public DetallePedido(final TipoSello tipoSello, final Integer cantidad, final BigDecimal precioUnitario) {
        this.tipoSello = tipoSello;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(final Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(final BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(final BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public TipoSello getTipoSello() {
        return tipoSello;
    }

    public void setTipoSello(final TipoSello tipoSello) {
        this.tipoSello = tipoSello;
    }

    public PedidoSello getPedido() {
        return pedido;
    }

    public void setPedido(final PedidoSello pedido) {
        this.pedido = pedido;
    }

}
