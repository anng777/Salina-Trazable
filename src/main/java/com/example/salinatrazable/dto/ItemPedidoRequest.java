package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import com.example.salinatrazable.domain.enums.TipoSello;

/**
 * Linea de un pedido de sellos.
 *
 * @param tipoSello tipo de sello solicitado
 * @param cantidad cantidad solicitada
 */
@Schema(description = "Linea de un pedido de sellos")
public record ItemPedidoRequest(
        @NotNull(message = "El tipo de sello es obligatorio") TipoSello tipoSello,
        @NotNull @Min(value = 1, message = "La cantidad minima es 1") Integer cantidad) {
}
