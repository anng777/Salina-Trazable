package com.example.salinatrazable.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Comunidad salinera propietaria de las pozas de extraccion.
 *
 * <p>Es la raiz de la jerarquia territorial del dominio: una comunidad agrupa a varias
 * familias salineras y, por transitividad, a sus pozas y lotes de sal.</p>
 */
@Entity
@Table(name = "comunidades")
public class ComunidadSalinera {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre de la comunidad (por ejemplo, Maras). */
    @Column(nullable = false, length = 120)
    private String nombre;

    /** Distrito donde se ubica la comunidad. */
    @Column(nullable = false, length = 80)
    private String distrito;

    /** Provincia donde se ubica la comunidad. */
    @Column(nullable = false, length = 80)
    private String provincia;

    /** Region donde se ubica la comunidad. */
    @Column(nullable = false, length = 80)
    private String region;

    /** Altitud en metros sobre el nivel del mar. */
    @Column(nullable = false)
    private Integer altitudMsnm;

    /** Fecha en la que la comunidad fue registrada en la plataforma. */
    @Column(nullable = false)
    private LocalDate fechaRegistro;

    /** Familias salineras que pertenecen a la comunidad (agregacion). */
    @OneToMany(mappedBy = "comunidad", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FamiliaSalinera> familias = new ArrayList<>();

    /**
     * Constructor vacio requerido por JPA.
     */
    public ComunidadSalinera() {
    }

    /**
     * Constructor de negocio.
     *
     * @param nombre nombre de la comunidad
     * @param distrito distrito de ubicacion
     * @param provincia provincia de ubicacion
     * @param region region de ubicacion
     * @param altitudMsnm altitud en metros sobre el nivel del mar
     */
    public ComunidadSalinera(final String nombre, final String distrito, final String provincia,
                             final String region, final Integer altitudMsnm) {
        this.nombre = nombre;
        this.distrito = distrito;
        this.provincia = provincia;
        this.region = region;
        this.altitudMsnm = altitudMsnm;
        this.fechaRegistro = LocalDate.now();
    }

    /**
     * Agrega una familia y mantiene ambos lados de la relacion.
     *
     * @param familia familia salinera a agregar
     */
    public void agregarFamilia(final FamiliaSalinera familia) {
        familias.add(familia);
        familia.setComunidad(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(final String distrito) {
        this.distrito = distrito;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(final String provincia) {
        this.provincia = provincia;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(final String region) {
        this.region = region;
    }

    public Integer getAltitudMsnm() {
        return altitudMsnm;
    }

    public void setAltitudMsnm(final Integer altitudMsnm) {
        this.altitudMsnm = altitudMsnm;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(final LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<FamiliaSalinera> getFamilias() {
        return familias;
    }

    public void setFamilias(final List<FamiliaSalinera> familias) {
        this.familias = familias;
    }
}
