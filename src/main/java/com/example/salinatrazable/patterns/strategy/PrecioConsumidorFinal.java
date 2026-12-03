package com.example.salinatrazable.patterns.strategy;

import com.example.salinatrazable.domain.enums.TipoCliente;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Politica de precio para consumidores finales: sin descuento, salvo compras por docena.
 */
@Component
public class PrecioConsumidorFinal extends EstrategiaPrecioBase {

    /** Cantidad a partir de la cual se aplica el descuento por docena. */
    private static final int CANTIDAD_DOCENA = 12;

    @Override
    public TipoCliente getTipoCliente() {
        return TipoCliente.CONSUMIDOR_FINAL;
    }

    @Override
    public BigDecimal getDescuentoPorcentaje(final int cantidad) {
        return cantidad >= CANTIDAD_DOCENA ? porcentaje(5) : BigDecimal.ZERO;
    }

    @Override
    public String getNombre() {
        return "Consumidor final (5% desde 12 sellos)";
    }
}
