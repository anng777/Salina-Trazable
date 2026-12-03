package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

/**
 * Datos de un pedido devueltos por la API.
 *
 * @param id identificador del pedido
 * @param numeroPedido numero unico del pedido
 * @param cliente nombre del cliente
 * @param tipoCliente segmento comercial
 * @param estado estado del pedido
 * @param total importe total
 * @param lineas cantidad de lineas del pedido
 * @param numeroGuia guia del despacho asociado
 * @param estadoDespacho estado del despacho asociado
 */
@Schema(description = "Datos de un pedido de sellos")
public record PedidoResponse(Long id, String numeroPedido, String cliente, String tipoCliente,
                             String estado, BigDecimal total, int lineas, String numeroGuia,
                             String estadoDespacho) {
}
