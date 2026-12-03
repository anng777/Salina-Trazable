package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import com.example.salinatrazable.domain.enums.TipoCliente;
import com.example.salinatrazable.domain.enums.TipoSello;

/**
 * Datos para cotizar un pedido de sellos.
 *
 * @param tipoSello tipo de sello solicitado
 * @param cantidad cantidad solicitada
 * @param tipoCliente segmento comercial del cliente
 */
@Schema(description = "Datos para cotizar un pedido de sellos")
public record CotizarPedidoRequest(
        @NotNull TipoSello tipoSello,
        @NotNull @Min(value = 1, message = "La cantidad minima es 1") Integer cantidad,
        @NotNull TipoCliente tipoCliente) {
}
