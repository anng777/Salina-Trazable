package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

/**
 * Resultado de la cotizacion de un pedido.
 *
 * @param tipoSello tipo de sello cotizado
 * @param cantidad cantidad solicitada
 * @param precioBase precio de lista del sello
 * @param precioUnitario precio unitario con descuento
 * @param descuentoPorcentaje porcentaje de descuento aplicado
 * @param total importe total de la linea
 * @param estrategia nombre de la estrategia de precio utilizada
 */
@Schema(description = "Cotizacion de un pedido de sellos")
public record CotizacionResponse(String tipoSello, int cantidad, BigDecimal precioBase,
                                 BigDecimal precioUnitario, BigDecimal descuentoPorcentaje,
                                 BigDecimal total, String estrategia) {
}
