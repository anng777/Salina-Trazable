package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

import com.example.salinatrazable.domain.enums.TipoProducto;

/**
 * Datos para envasar un lote en una presentacion comercial.
 *
 * @param tipo presentacion a crear (frasco o saco)
 * @param pesoGramos peso del producto en gramos
 * @param materialEnvase material del envase (opcional, por defecto vidrio)
 * @param pesoNetoKg peso neto para los sacos (opcional)
 */
@Schema(description = "Datos para envasar un lote")
public record CrearProductoRequest(
        @NotNull(message = "El tipo de producto es obligatorio") TipoProducto tipo,
        @NotNull @Min(value = 50, message = "El peso minimo es 50 gramos")
        @Schema(example = "250") Integer pesoGramos,
        String materialEnvase,
        @DecimalMin(value = "0.1", message = "El peso neto debe ser positivo")
        BigDecimal pesoNetoKg) {
}
