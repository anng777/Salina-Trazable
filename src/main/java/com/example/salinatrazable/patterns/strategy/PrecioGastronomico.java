package com.example.salinatrazable.patterns.strategy;

import com.example.salinatrazable.domain.enums.TipoCliente;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Politica de precio para clientes gastronomicos (restaurantes y hoteles).
 */
@Component
public class PrecioGastronomico extends EstrategiaPrecioBase {

    /** Cantidad a partir de la cual se aplica el descuento por volumen. */
    private static final int CANTIDAD_VOLUMEN = 50;

    @Override
    public TipoCliente getTipoCliente() {
        return TipoCliente.GASTRONOMICO;
    }

    @Override
    public BigDecimal getDescuentoPorcentaje(final int cantidad) {
        return cantidad >= CANTIDAD_VOLUMEN ? porcentaje(18) : porcentaje(10);
    }

    @Override
    public String getNombre() {
        return "Gastronomico (10%, 18% desde 50 sellos)";
    }
}
