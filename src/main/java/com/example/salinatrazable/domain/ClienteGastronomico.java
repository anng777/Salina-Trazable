package com.example.salinatrazable.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.example.salinatrazable.domain.enums.TipoCliente;

/**
 * Restaurante u hotel que compra sal gourmet.
 * Se registra con su nombre comercial y el tipo de cocina que atiende.
 */
@Entity
@Table(name = "clientes_gastronomico")
public class ClienteGastronomico extends Cliente {

    /** Nombre comercial del establecimiento. */
    @Column(nullable = false, length = 120)
    private String nombreComercial;

    /** Tipo de cocina o servicio que ofrece. */
    @Column(nullable = false, length = 60)
    private String tipoCocina;

    /** Direccion del establecimiento (opcional). */
    @Column(nullable = true, length = 200)
    private String direccion;

    /**
     * Constructor vacio requerido por JPA.
     */
    public ClienteGastronomico() {
    }

    /**
     * Registra un cliente gastronomico.
     *
     * @param nombre nombre del contacto
     * @param correo correo de contacto
     * @param nombreComercial nombre comercial
     * @param tipoCocina tipo de cocina
     */
    public ClienteGastronomico(final String nombre,
                               final String correo,
                               final String nombreComercial,
                               final String tipoCocina) {
        super(nombre, correo, TipoCliente.GASTRONOMICO);
        this.nombreComercial = nombreComercial;
        this.tipoCocina = tipoCocina;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(final String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getTipoCocina() {
        return tipoCocina;
    }

    public void setTipoCocina(final String tipoCocina) {
        this.tipoCocina = tipoCocina;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(final String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String getResumenFiscal() {
        return "GASTRONOMICO - " + nombreComercial;
    }

}
