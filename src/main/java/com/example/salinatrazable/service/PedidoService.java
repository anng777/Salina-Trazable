package com.example.salinatrazable.service;

import com.example.salinatrazable.dto.CotizacionResponse;
import com.example.salinatrazable.dto.CotizarPedidoRequest;
import com.example.salinatrazable.dto.CrearPedidoRequest;
import com.example.salinatrazable.dto.PedidoResponse;

import java.util.List;

/**
 * Servicio de pedidos de sellos: cotiza con Strategy y genera el despacho al atender.
 */
public interface PedidoService {

    /**
     * Cotiza un pedido aplicando la estrategia de precio del segmento del cliente.
     *
     * @param request datos de la cotizacion
     * @return cotizacion con precio unitario y total
     */
    CotizacionResponse cotizar(CotizarPedidoRequest request);

    /**
     * Registra un pedido de sellos para un cliente.
     *
     * @param request datos del pedido
     * @return pedido registrado
     */
    PedidoResponse crear(CrearPedidoRequest request);

    /**
     * Lista los pedidos registrados.
     *
     * @return pedidos del mas reciente al mas antiguo
     */
    List<PedidoResponse> listar();

    /**
     * Atiende un pedido y genera su despacho.
     *
     * @param id identificador del pedido
     * @return pedido atendido con su despacho
     */
    PedidoResponse atender(Long id);
}
