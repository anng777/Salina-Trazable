package com.example.salinatrazable.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.example.salinatrazable.domain.enums.TipoCliente;

/**
 * Empresa distribuidora que revende sal artesanal.
 * Se identifica fiscalmente con RUC y opera por zonas de cobertura.
 */
@Entity
@Table(name = "clientes_distribuidor")
public class Distribuidor extends Cliente {

    /** RUC del distribuidor. */
    @Column(nullable = false, length = 11, unique = true)
    private String ruc;

    /** Razon social registrada. */
    @Column(nullable = false, length = 150)
    private String razonSocial;

    /** Zona geografica de cobertura. */
    @Column(nullable = false, length = 120)
    private String zonaCobertura;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Distribuidor() {
    }

    /**
     * Registra un distribuidor.
     *
     * @param nombre nombre comercial
     * @param correo correo de contacto
     * @param ruc RUC
     * @param razonSocial razon social
     * @param zonaCobertura zona de cobertura
     */
    public Distribuidor(final String nombre,
                        final String correo,
                        final String ruc,
                        final String razonSocial,
                        final String zonaCobertura) {
        super(nombre, correo, TipoCliente.DISTRIBUIDOR);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.zonaCobertura = zonaCobertura;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(final String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(final String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getZonaCobertura() {
        return zonaCobertura;
    }

    public void setZonaCobertura(final String zonaCobertura) {
        this.zonaCobertura = zonaCobertura;
    }

    @Override
    public String getResumenFiscal() {
        return "RUC " + ruc + " - " + razonSocial;
    }

}
