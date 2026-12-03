package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.salinatrazable.domain.enums.NivelCalidad;

/**
 * Datos para registrar un control de calidad de un lote.
 *
 * @param fechaControl fecha del control
 * @param humedadPorcentaje porcentaje de humedad
 * @param impurezasPorcentaje porcentaje de impurezas
 * @param nivel nivel de calidad asignado
 * @param observacion observacion del inspector
 */
@Schema(description = "Datos de un control de calidad")
public record ControlCalidadRequest(
        @NotNull @PastOrPresent LocalDate fechaControl,
        @NotNull @DecimalMin("0.0") @DecimalMax("100.0") BigDecimal humedadPorcentaje,
        @NotNull @DecimalMin("0.0") @DecimalMax("100.0") BigDecimal impurezasPorcentaje,
        @NotNull NivelCalidad nivel,
        String observacion) {
}
