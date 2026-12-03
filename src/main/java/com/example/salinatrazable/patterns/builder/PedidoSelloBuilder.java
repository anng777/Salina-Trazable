package com.example.salinatrazable.patterns.builder;

import com.example.salinatrazable.domain.Cliente;
import com.example.salinatrazable.domain.DetallePedido;
import com.example.salinatrazable.domain.PedidoSello;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.exception.ReglaNegocioException;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Constructor paso a paso de un pedido de sellos (patrón <b>Builder</b>).
 *
 * <p><b>Problema:</b> un pedido se arma con muchos datos opcionales y obligatorios
 * (cliente, observación, líneas con tipo, cantidad y precio). Si el servicio lo construyera
 * con un constructor de diez parámetros, el código sería ilegible y fácil de equivocar en el
 * orden de los argumentos.</p>
 *
 * <p><b>Solución:</b> el Builder expone métodos encadenados con nombres explícitos y valida
 * al final que el pedido esté completo antes de entregarlo. El servicio de pedidos queda
 * enfocado en las reglas de negocio y no en el armado del objeto.</p>
 */
public class PedidoSelloBuilder {

    /** Pedido que se está construyendo. */
    private final PedidoSello pedido;

    /**
     * Inicia la construcción con los datos obligatorios de cabecera.
     *
     * @param numeroPedido número único generado por el Singleton
     * @param fechaSolicitud fecha de la solicitud
     */
    public PedidoSelloBuilder(final String numeroPedido, final LocalDate fechaSolicitud) {
        this.pedido = new PedidoSello(numeroPedido, fechaSolicitud);
    }

    /**
     * Asigna el cliente del pedido.
     *
     * @param cliente cliente que solicita los sellos
     * @return el mismo builder para encadenar llamadas
     */
    public PedidoSelloBuilder conCliente(final Cliente cliente) {
        this.pedido.setCliente(cliente);
        return this;
    }

    /**
     * Agrega una observación al pedido.
     *
     * @param observacion texto libre del cliente
     * @return el mismo builder
     */
    public PedidoSelloBuilder conObservacion(final String observacion) {
        this.pedido.setObservacion(observacion);
        return this;
    }

    /**
     * Agrega una línea al pedido con su precio ya calculado por la estrategia.
     *
     * @param tipoSello tipo de sello solicitado
     * @param cantidad cantidad solicitada
     * @param precioUnitario precio unitario calculado
     * @return el mismo builder
     */
    public PedidoSelloBuilder conLinea(final TipoSello tipoSello, final int cantidad,
                                       final BigDecimal precioUnitario) {
        this.pedido.agregarDetalle(new DetallePedido(tipoSello, cantidad, precioUnitario));
        return this;
    }

    /**
     * Valida y devuelve el pedido construido.
     *
     * @return pedido listo para persistir
     * @throws ReglaNegocioException si falta el cliente o no tiene líneas
     */
    public PedidoSello construir() {
        if (pedido.getCliente() == null) {
            throw new ReglaNegocioException("El pedido debe tener un cliente asignado");
        }
        if (pedido.getDetalles().isEmpty()) {
            throw new ReglaNegocioException("El pedido debe tener al menos una linea de sellos");
        }
        pedido.recalcularTotal();
        return pedido;
    }
}
