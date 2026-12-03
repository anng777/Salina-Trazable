package com.example.salinatrazable.patterns.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Base comun de las estrategias de precio.
 *
 * <p>Implementa el calculo del precio con descuento para que cada estrategia concreta solo
 * declare su politica (que porcentaje aplica y en que condiciones).</p>
 */
public abstract class EstrategiaPrecioBase implements EstrategiaPrecio {

    /** Cien, usado para convertir porcentajes. */
    protected static final BigDecimal CIEN = BigDecimal.valueOf(100);

    @Override
    public BigDecimal calcularPrecioUnitario(final BigDecimal precioBase, final int cantidad) {
        BigDecimal factor = BigDecimal.ONE.subtract(
                getDescuentoPorcentaje(cantidad).divide(CIEN, 4, RoundingMode.HALF_UP));
        return precioBase.multiply(factor).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Devuelve un porcentaje como BigDecimal listo para usar en el calculo.
     *
     * @param valor porcentaje entero
     * @return porcentaje en formato decimal
     */
    protected BigDecimal porcentaje(final int valor) {
        return BigDecimal.valueOf(valor);
    }
}
