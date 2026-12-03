package com.example.salinatrazable.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.example.salinatrazable.domain.enums.TipoProducto;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * Presentacion de sal a granel en saco de polipropileno.
 * Su precio base se calcula por kilogramo de producto.
 */
@Entity
@Table(name = "productos_saco")
public class SacoSalArtesanal extends ProductoSal {

    /** Tipo de saco utilizado. */
    @Column(nullable = false, length = 60)
    private String tipoSaco;

    /** Peso neto del saco en kilogramos. */
    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal pesoNetoKg;

    /**
     * Constructor vacio requerido por JPA.
     */
    public SacoSalArtesanal() {
    }

    /**
     * Crea un saco de sal a granel.
     *
     * @param codigoProducto codigo unico
     * @param pesoGramos peso en gramos
     * @param fechaEnvasado fecha de envasado
     * @param tipoSaco tipo de saco
     * @param pesoNetoKg peso neto en kilogramos
     */
    public SacoSalArtesanal(final String codigoProducto,
                            final Integer pesoGramos,
                            final LocalDate fechaEnvasado,
                            final String tipoSaco,
                            final BigDecimal pesoNetoKg) {
        super(codigoProducto, pesoGramos, fechaEnvasado);
        this.tipoSaco = tipoSaco;
        this.pesoNetoKg = pesoNetoKg;
    }

    public String getTipoSaco() {
        return tipoSaco;
    }

    public void setTipoSaco(final String tipoSaco) {
        this.tipoSaco = tipoSaco;
    }

    public BigDecimal getPesoNetoKg() {
        return pesoNetoKg;
    }

    public void setPesoNetoKg(final BigDecimal pesoNetoKg) {
        this.pesoNetoKg = pesoNetoKg;
    }

    private static final BigDecimal PRECIO_POR_KG = BigDecimal.valueOf(3.20);

    @Override
    public TipoProducto getTipoProducto() {
        return TipoProducto.SACO;
    }

    @Override
    public BigDecimal getPrecioBase() {
        return pesoNetoKg.multiply(PRECIO_POR_KG).setScale(2, RoundingMode.HALF_UP);
    }

}
