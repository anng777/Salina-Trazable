package com.example.salinatrazable.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.example.salinatrazable.domain.enums.TipoProducto;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * Presentacion de sal gourmet en frasco de vidrio.
 * Su precio base se calcula por gramo de producto.
 */
@Entity
@Table(name = "productos_frasco")
public class FrascoSalArtesanal extends ProductoSal {

    /** Material del envase (vidrio, ceramica). */
    @Column(nullable = false, length = 60)
    private String materialEnvase;

    /** Indica si el frasco lleva precinto termico. */
    @Column(nullable = false)
    private Boolean precintoTermico;

    /**
     * Constructor vacio requerido por JPA.
     */
    public FrascoSalArtesanal() {
    }

    /**
     * Crea un frasco de sal gourmet.
     *
     * @param codigoProducto codigo unico
     * @param pesoGramos peso en gramos
     * @param fechaEnvasado fecha de envasado
     * @param materialEnvase material del envase
     */
    public FrascoSalArtesanal(final String codigoProducto,
                              final Integer pesoGramos,
                              final LocalDate fechaEnvasado,
                              final String materialEnvase) {
        super(codigoProducto, pesoGramos, fechaEnvasado);
        this.materialEnvase = materialEnvase;
        this.precintoTermico = Boolean.TRUE;
    }

    public String getMaterialEnvase() {
        return materialEnvase;
    }

    public void setMaterialEnvase(final String materialEnvase) {
        this.materialEnvase = materialEnvase;
    }

    public Boolean getPrecintoTermico() {
        return precintoTermico;
    }

    public void setPrecintoTermico(final Boolean precintoTermico) {
        this.precintoTermico = precintoTermico;
    }

    private static final BigDecimal PRECIO_POR_GRAMO = BigDecimal.valueOf(0.025);

    @Override
    public TipoProducto getTipoProducto() {
        return TipoProducto.FRASCO;
    }

    @Override
    public BigDecimal getPrecioBase() {
        return BigDecimal.valueOf(getPesoGramos())
                .multiply(PRECIO_POR_GRAMO)
                .setScale(2, RoundingMode.HALF_UP);
    }

}
