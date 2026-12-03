package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import com.example.salinatrazable.domain.enums.TipoSello;

/**
 * Datos para generar un sello QR para un producto.
 *
 * @param productoId producto que recibira el sello
 * @param tipoSello tipo de sello requerido
 */
@Schema(description = "Datos para generar un sello QR")
public record GenerarSelloRequest(
        @NotNull(message = "El producto es obligatorio")
        @Schema(example = "1") Long productoId,
        @NotNull(message = "El tipo de sello es obligatorio")
        TipoSello tipoSello) {
}
