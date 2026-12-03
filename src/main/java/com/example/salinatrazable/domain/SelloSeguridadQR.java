package com.example.salinatrazable.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.salinatrazable.domain.enums.EstadoSello;
import com.example.salinatrazable.domain.enums.TipoSello;

/**
 * Sello de seguridad con codigo QR adherido a un producto.
 * El token es unico, lo genera el Singleton y permite verificar el origen del producto.
 */
@Entity
@Table(name = "sellos")
public class SelloSeguridadQR {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Codigo legible impreso junto al QR. */
    @Column(nullable = false, length = 40, unique = true)
    private String codigoSello;

    /** Token unico contenido en el QR. */
    @Column(nullable = false, length = 64, unique = true)
    private String token;

    /** URL publica de verificacion. */
    @Column(nullable = false, length = 200)
    private String urlVerificacion;

    /** Fecha y hora de generacion del sello. */
    @Column(nullable = false)
    private LocalDateTime fechaGeneracion;

    /** Estado actual del sello. */
    @Column(nullable = false)
    private EstadoSello estado;

    /** Cantidad de veces que el sello fue escaneado. */
    @Column(nullable = false)
    private Integer escaneos;

    /** Tipo de sello (estandar, gourmet o granel). */
    @Column(nullable = false)
    private TipoSello tipoSello;

    /** Producto al que se adhiere el sello. */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", unique = true, nullable = false)
    private ProductoSal producto;

    /** Verificaciones realizadas sobre el sello. */
    @OneToMany(mappedBy = "sello", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VerificacionConsumidor> verificaciones = new ArrayList<>();

    /**
     * Constructor vacio requerido por JPA.
     */
    public SelloSeguridadQR() {
    }

    /**
     * Genera un sello en estado GENERADO.
     *
     * @param codigoSello codigo legible del sello
     * @param token token unico del QR
     * @param urlVerificacion URL de verificacion
     * @param tipoSello tipo de sello
     */
    public SelloSeguridadQR(final String codigoSello,
                            final String token,
                            final String urlVerificacion,
                            final TipoSello tipoSello) {
        this.codigoSello = codigoSello;
        this.token = token;
        this.urlVerificacion = urlVerificacion;
        this.tipoSello = tipoSello;
        this.fechaGeneracion = LocalDateTime.now();
        this.estado = EstadoSello.GENERADO;
        this.escaneos = 0;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getCodigoSello() {
        return codigoSello;
    }

    public void setCodigoSello(final String codigoSello) {
        this.codigoSello = codigoSello;
    }

    public String getToken() {
        return token;
    }

    public void setToken(final String token) {
        this.token = token;
    }

    public String getUrlVerificacion() {
        return urlVerificacion;
    }

    public void setUrlVerificacion(final String urlVerificacion) {
        this.urlVerificacion = urlVerificacion;
    }

    public LocalDateTime getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(final LocalDateTime fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public EstadoSello getEstado() {
        return estado;
    }

    public void setEstado(final EstadoSello estado) {
        this.estado = estado;
    }

    public Integer getEscaneos() {
        return escaneos;
    }

    public void setEscaneos(final Integer escaneos) {
        this.escaneos = escaneos;
    }

    public TipoSello getTipoSello() {
        return tipoSello;
    }

    public void setTipoSello(final TipoSello tipoSello) {
        this.tipoSello = tipoSello;
    }

    public ProductoSal getProducto() {
        return producto;
    }

    public void setProducto(final ProductoSal producto) {
        this.producto = producto;
    }

    public List<VerificacionConsumidor> getVerificaciones() {
        return verificaciones;
    }

    public void setVerificaciones(final List<VerificacionConsumidor> verificaciones) {
        this.verificaciones = verificaciones;
    }

    public int registrarEscaneo() {
        this.escaneos = this.escaneos + 1;
        return this.escaneos;
    }

    public void activar() {
        this.estado = EstadoSello.ACTIVO;
    }

    public void anular() {
        this.estado = EstadoSello.ANULADO;
    }

}
