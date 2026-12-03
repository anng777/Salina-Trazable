package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.salinatrazable.domain.enums.TipoSal;

/**
 * Datos para registrar un lote de sal artesanal.
 *
 * @param pozaId poza de origen
 * @param fechaProduccion fecha de produccion
 * @param cantidadKg cantidad producida en kilogramos
 * @param tipoSal variedad de sal
 * @param observaciones observaciones del productor
 */
@Schema(description = "Datos para registrar un lote de sal artesanal")
public record CrearLoteRequest(
        @NotNull(message = "La poza es obligatoria")
        @Schema(example = "1") Long pozaId,
        @NotNull(message = "La fecha de produccion es obligatoria")
        @PastOrPresent(message = "La fecha de produccion no puede ser futura")
        LocalDate fechaProduccion,
        @NotNull(message = "La cantidad es obligatoria")
        @DecimalMin(value = "1.0", message = "La cantidad minima es 1 kg")
        @Schema(example = "250.50") BigDecimal cantidadKg,
        @NotNull(message = "El tipo de sal es obligatorio")
        TipoSal tipoSal,
        @Size(max = 300, message = "Las observaciones no deben superar 300 caracteres")
        String observaciones) {
}
