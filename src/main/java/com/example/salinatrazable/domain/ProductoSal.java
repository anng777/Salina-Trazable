package com.example.salinatrazable.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.example.salinatrazable.domain.enums.TipoProducto;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Producto de sal envasado y listo para la venta.
 * Es una clase abstracta: cada presentacion (frasco o saco) define su precio base y su tipo.
 */
@Entity
@Table(name = "productos")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo_producto", discriminatorType = DiscriminatorType.STRING)
public abstract class ProductoSal {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Codigo unico del producto. */
    @Column(nullable = false, length = 40, unique = true)
    private String codigoProducto;

    /** Peso del producto en gramos. */
    @Column(nullable = false)
    private Integer pesoGramos;

    /** Fecha de envasado del producto. */
    @Column(nullable = false)
    private LocalDate fechaEnvasado;

    /** Lote al que pertenece el producto. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = false)
    private LoteSalArtesanal lote;

    /** Sello QR asociado al producto. */
    @OneToOne(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private SelloSeguridadQR sello;

    /**
     * Constructor vacio requerido por JPA.
     */
    public ProductoSal() {
    }

    /**
     * Crea un producto envasado.
     *
     * @param codigoProducto codigo unico
     * @param pesoGramos peso en gramos
     * @param fechaEnvasado fecha de envasado
     */
    public ProductoSal(final String codigoProducto, final Integer pesoGramos, final LocalDate fechaEnvasado) {
        this.codigoProducto = codigoProducto;
        this.pesoGramos = pesoGramos;
        this.fechaEnvasado = fechaEnvasado;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(final String codigoProducto) {
        this.codigoProducto = codigoProducto;
    }

    public Integer getPesoGramos() {
        return pesoGramos;
    }

    public void setPesoGramos(final Integer pesoGramos) {
        this.pesoGramos = pesoGramos;
    }

    public LocalDate getFechaEnvasado() {
        return fechaEnvasado;
    }

    public void setFechaEnvasado(final LocalDate fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    public LoteSalArtesanal getLote() {
        return lote;
    }

    public void setLote(final LoteSalArtesanal lote) {
        this.lote = lote;
    }

    public SelloSeguridadQR getSello() {
        return sello;
    }

    public void setSello(final SelloSeguridadQR sello) {
        this.sello = sello;
    }

    public abstract TipoProducto getTipoProducto();

    public abstract BigDecimal getPrecioBase();

    public void asignarSello(final SelloSeguridadQR nuevoSello) {
        this.sello = nuevoSello;
        nuevoSello.setProducto(this);
    }

}
