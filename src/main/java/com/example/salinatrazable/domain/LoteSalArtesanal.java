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

import com.example.salinatrazable.domain.enums.EstadoLote;
import com.example.salinatrazable.domain.enums.TipoSal;

/**
 * Lote de sal artesanal producido en una poza.
 * Es el eje de la trazabilidad: agrupa productos, certificado y controles de calidad.
 */
@Entity
@Table(name = "lotes")
public class LoteSalArtesanal {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Codigo unico generado por el Singleton. */
    @Column(nullable = false, length = 40, unique = true)
    private String codigoLote;

    /** Fecha en que se extrajo la sal. */
    @Column(nullable = false)
    private LocalDate fechaProduccion;

    /** Fecha de envasado (opcional). */
    @Column(nullable = true)
    private LocalDate fechaEnvasado;

    /** Cantidad producida en kilogramos. */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal cantidadKg;

    /** Variedad de sal del lote. */
    @Column(nullable = false)
    private TipoSal tipoSal;

    /** Estado del ciclo de vida del lote. */
    @Column(nullable = false)
    private EstadoLote estado;

    /** Observaciones del productor (opcional). */
    @Column(nullable = true, length = 300)
    private String observaciones;

    /** Poza de origen del lote. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "poza_id", nullable = false)
    private PozaExtraccion poza;

    /** Productos envasados del lote. */
    @OneToMany(mappedBy = "lote", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductoSal> productos = new ArrayList<>();

    /** Certificado gourmet del lote, si existe. */
    @OneToOne(mappedBy = "lote", cascade = CascadeType.ALL, orphanRemoval = true)
    private CertificadoGourmet certificado;

    /**
     * Constructor vacio requerido por JPA.
     */
    public LoteSalArtesanal() {
    }

    /**
     * Registra un lote en estado REGISTRADO.
     *
     * @param codigoLote codigo unico
     * @param fechaProduccion fecha de produccion
     * @param cantidadKg cantidad en kilogramos
     * @param tipoSal variedad de sal
     */
    public LoteSalArtesanal(final String codigoLote,
                            final LocalDate fechaProduccion,
                            final BigDecimal cantidadKg,
                            final TipoSal tipoSal) {
        this.codigoLote = codigoLote;
        this.fechaProduccion = fechaProduccion;
        this.cantidadKg = cantidadKg;
        this.tipoSal = tipoSal;
        this.estado = EstadoLote.REGISTRADO;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getCodigoLote() {
        return codigoLote;
    }

    public void setCodigoLote(final String codigoLote) {
        this.codigoLote = codigoLote;
    }

    public LocalDate getFechaProduccion() {
        return fechaProduccion;
    }

    public void setFechaProduccion(final LocalDate fechaProduccion) {
        this.fechaProduccion = fechaProduccion;
    }

    public LocalDate getFechaEnvasado() {
        return fechaEnvasado;
    }

    public void setFechaEnvasado(final LocalDate fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    public BigDecimal getCantidadKg() {
        return cantidadKg;
    }

    public void setCantidadKg(final BigDecimal cantidadKg) {
        this.cantidadKg = cantidadKg;
    }

    public TipoSal getTipoSal() {
        return tipoSal;
    }

    public void setTipoSal(final TipoSal tipoSal) {
        this.tipoSal = tipoSal;
    }

    public EstadoLote getEstado() {
        return estado;
    }

    public void setEstado(final EstadoLote estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(final String observaciones) {
        this.observaciones = observaciones;
    }

    public PozaExtraccion getPoza() {
        return poza;
    }

    public void setPoza(final PozaExtraccion poza) {
        this.poza = poza;
    }

    public List<ProductoSal> getProductos() {
        return productos;
    }

    public void setProductos(final List<ProductoSal> productos) {
        this.productos = productos;
    }

    public CertificadoGourmet getCertificado() {
        return certificado;
    }

    public void setCertificado(final CertificadoGourmet certificado) {
        this.certificado = certificado;
    }

    public void agregarProducto(final ProductoSal producto) {
        productos.add(producto);
        producto.setLote(this);
    }

    public void marcarEnControl() {
        this.estado = EstadoLote.EN_CONTROL;
    }

    public void certificar() {
        this.estado = EstadoLote.CERTIFICADO;
    }

}
