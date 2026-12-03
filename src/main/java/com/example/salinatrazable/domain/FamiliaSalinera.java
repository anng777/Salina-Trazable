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

/**
 * Familia salinera que administra una o mas pozas de extraccion.
 * La comunidad agrupa familias y cada familia registra sus pozas y lotes.
 */
@Entity
@Table(name = "familias")
public class FamiliaSalinera {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Codigo unico que identifica a la familia. */
    @Column(nullable = false, length = 40, unique = true)
    private String codigoFamiliar;

    /** Nombre del representante de la familia. */
    @Column(nullable = false, length = 80)
    private String nombre;

    /** Apellido del representante de la familia. */
    @Column(nullable = false, length = 80)
    private String apellido;

    /** Telefono de contacto (opcional). */
    @Column(nullable = true, length = 20)
    private String telefono;

    /** Indica si la familia sigue produciendo sal. */
    @Column(nullable = false)
    private Boolean activa;

    /** Fecha de registro en la plataforma. */
    @Column(nullable = false)
    private LocalDate fechaRegistro;

    /** Comunidad a la que pertenece la familia. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comunidad_id", nullable = false)
    private ComunidadSalinera comunidad;

    /** Pozas que administra la familia. */
    @OneToMany(mappedBy = "familia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PozaExtraccion> pozas = new ArrayList<>();

    /**
     * Constructor vacio requerido por JPA.
     */
    public FamiliaSalinera() {
    }

    /**
     * Crea una familia salinera activa.
     *
     * @param codigoFamiliar codigo unico
     * @param nombre nombre del representante
     * @param apellido apellido del representante
     */
    public FamiliaSalinera(final String codigoFamiliar, final String nombre, final String apellido) {
        this.codigoFamiliar = codigoFamiliar;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaRegistro = LocalDate.now();
        this.activa = Boolean.TRUE;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getCodigoFamiliar() {
        return codigoFamiliar;
    }

    public void setCodigoFamiliar(final String codigoFamiliar) {
        this.codigoFamiliar = codigoFamiliar;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(final String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(final String telefono) {
        this.telefono = telefono;
    }

    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(final Boolean activa) {
        this.activa = activa;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(final LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public ComunidadSalinera getComunidad() {
        return comunidad;
    }

    public void setComunidad(final ComunidadSalinera comunidad) {
        this.comunidad = comunidad;
    }

    public List<PozaExtraccion> getPozas() {
        return pozas;
    }

    public void setPozas(final List<PozaExtraccion> pozas) {
        this.pozas = pozas;
    }

    public void agregarPoza(final PozaExtraccion poza) {
        pozas.add(poza);
        poza.setFamilia(this);
    }

}
