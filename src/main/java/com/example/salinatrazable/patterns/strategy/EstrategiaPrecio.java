package com.example.salinatrazable.patterns.strategy;

import com.example.salinatrazable.domain.enums.TipoCliente;

import java.math.BigDecimal;

/**
 * Estrategia de calculo de precios de sellos (patron <b>Strategy</b>).
 *
 * <p><b>Problema:</b> el precio de un sello cambia segun el segmento del cliente
 * (consumidor final, distribuidor o gastronomico) y segun el volumen del pedido. Si se
 * resolviera con condicionales dentro del servicio de pedidos, cada nueva politica
 * comercial obligaria a modificar y volver a probar ese servicio.</p>
 *
 * <p><b>Solucion:</b> cada politica de precio se encapsula en una estrategia
 * intercambiable que implementa este contrato. El contexto ({@code CalculadoraPrecios})
 * elige la estrategia segun el tipo de cliente, de modo que agregar una politica nueva
 * solo requiere una clase nueva.</p>
 */
public interface EstrategiaPrecio {

    /**
     * Segmento de cliente al que aplica la estrategia.
     *
     * @return tipo de cliente soportado
     */
    TipoCliente getTipoCliente();

    /**
     * Calcula el precio unitario final del sello.
     *
     * @param precioBase precio de lista del tipo de sello
     * @param cantidad cantidad de sellos del pedido
     * @return precio unitario con descuento aplicado
     */
    BigDecimal calcularPrecioUnitario(BigDecimal precioBase, int cantidad);

    /**
     * Porcentaje de descuento aplicado para la cantidad indicada.
     *
     * @param cantidad cantidad de sellos
     * @return porcentaje de descuento (0 a 100)
     */
    BigDecimal getDescuentoPorcentaje(int cantidad);

    /**
     * Nombre legible de la estrategia.
     *
     * @return nombre de la politica de precio
     */
    String getNombre();
}
