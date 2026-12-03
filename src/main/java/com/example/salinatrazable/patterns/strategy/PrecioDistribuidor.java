package com.example.salinatrazable.patterns.strategy;

import com.example.salinatrazable.domain.enums.TipoCliente;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Politica de precio para distribuidores: descuento base y descuento por volumen.
 */
@Component
public class PrecioDistribuidor extends EstrategiaPrecioBase {

    /** Cantidad a partir de la cual se aplica el descuento por volumen. */
    private static final int CANTIDAD_MAYORISTA = 100;

    @Override
    public TipoCliente getTipoCliente() {
        return TipoCliente.DISTRIBUIDOR;
    }

    @Override
    public BigDecimal getDescuentoPorcentaje(final int cantidad) {
        return cantidad >= CANTIDAD_MAYORISTA ? porcentaje(20) : porcentaje(15);
    }

    @Override
    public String getNombre() {
        return "Distribuidor (15%, 20% desde 100 sellos)";
    }
}
