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
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.salinatrazable.domain.enums.EstadoPoza;

/**
 * Poza de cristalizacion donde se extrae la sal.
 * Solo las pozas activas pueden originar nuevos lotes.
 */
@Entity
@Table(name = "pozas")
public class PozaExtraccion {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Codigo unico de la poza. */
    @Column(nullable = false, length = 30, unique = true)
    private String codigo;

    /** Nombre descriptivo de la poza. */
    @Column(nullable = false, length = 80)
    private String nombre;

    /** Area de la poza en metros cuadrados. */
    @Column(nullable = false)
    private Double areaMetrosCuadrados;

    /** Fecha de la ultima extraccion (opcional). */
    @Column(nullable = true)
    private LocalDate fechaUltimaExtraccion;

    /** Situacion operativa de la poza. */
    @Column(nullable = false)
    private EstadoPoza estado;

    /** Familia propietaria de la poza. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "familia_id", nullable = false)
    private FamiliaSalinera familia;

    /** Lotes de sal extraidos de la poza. */
    @OneToMany(mappedBy = "poza", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LoteSalArtesanal> lotes = new ArrayList<>();

    /**
     * Constructor vacio requerido por JPA.
     */
    public PozaExtraccion() {
    }

    /**
     * Crea una poza activa.
     *
     * @param codigo codigo unico
     * @param nombre nombre de la poza
     * @param areaMetrosCuadrados area en metros cuadrados
     */
    public PozaExtraccion(final String codigo, final String nombre, final Double areaMetrosCuadrados) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.areaMetrosCuadrados = areaMetrosCuadrados;
        this.estado = EstadoPoza.ACTIVA;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(final String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public Double getAreaMetrosCuadrados() {
        return areaMetrosCuadrados;
    }

    public void setAreaMetrosCuadrados(final Double areaMetrosCuadrados) {
        this.areaMetrosCuadrados = areaMetrosCuadrados;
    }

    public LocalDate getFechaUltimaExtraccion() {
        return fechaUltimaExtraccion;
    }

    public void setFechaUltimaExtraccion(final LocalDate fechaUltimaExtraccion) {
        this.fechaUltimaExtraccion = fechaUltimaExtraccion;
    }

    public EstadoPoza getEstado() {
        return estado;
    }

    public void setEstado(final EstadoPoza estado) {
        this.estado = estado;
    }

    public FamiliaSalinera getFamilia() {
        return familia;
    }

    public void setFamilia(final FamiliaSalinera familia) {
        this.familia = familia;
    }

    public List<LoteSalArtesanal> getLotes() {
        return lotes;
    }

    public void setLotes(final List<LoteSalArtesanal> lotes) {
        this.lotes = lotes;
    }

    public void registrarExtraccion(final LocalDate fecha) {
        this.fechaUltimaExtraccion = fecha;
    }

    public boolean estaDisponible() {
        return this.estado == EstadoPoza.ACTIVA;
    }

}
