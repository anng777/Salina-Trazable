package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.salinatrazable.domain.enums.NivelCalidad;
import com.example.salinatrazable.domain.enums.TipoSal;

/**
 * Datos para ejecutar el proceso completo de trazabilidad en una sola solicitud.
 *
 * @param pozaId poza de origen
 * @param fechaProduccion fecha de producción
 * @param cantidadKg cantidad producida en kilogramos
 * @param tipoSal variedad de sal
 * @param humedadPorcentaje humedad medida en el control
 * @param impurezasPorcentaje impurezas medidas en el control
 * @param nivel nivel de calidad asignado
 * @param entidadCertificadora entidad que certifica el lote
 * @param fechaVencimiento vencimiento del certificado
 * @param puntaje puntaje de la evaluación
 * @param pesoGramos peso del frasco que se envasará
 */
@Schema(description = "Proceso completo: lote, control, certificado, producto y sello")
public record SolicitudLoteCompleto(
        @NotNull @Schema(example = "1") Long pozaId,
        @NotNull @PastOrPresent LocalDate fechaProduccion,
        @NotNull @DecimalMin("1.0") @Schema(example = "180.50") BigDecimal cantidadKg,
        @NotNull TipoSal tipoSal,
        @NotNull @DecimalMin("0.0") @DecimalMax("100.0") BigDecimal humedadPorcentaje,
        @NotNull @DecimalMin("0.0") @DecimalMax("100.0") BigDecimal impurezasPorcentaje,
        @NotNull NivelCalidad nivel,
        @NotBlank @Schema(example = "INDECOPI") String entidadCertificadora,
        @NotNull @Future LocalDate fechaVencimiento,
        @NotNull @DecimalMin("0.0") @DecimalMax("100.0") Double puntaje,
        @NotNull @Min(50) @Schema(example = "250") Integer pesoGramos) {
}
