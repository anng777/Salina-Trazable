package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Datos para certificar un lote como gourmet.
 *
 * @param entidadCertificadora entidad que emite el certificado
 * @param fechaVencimiento fecha de vencimiento del certificado
 * @param puntaje puntaje obtenido en la evaluacion
 */
@Schema(description = "Datos para certificar un lote gourmet")
public record CertificadoRequest(
        @NotBlank @Size(max = 120) String entidadCertificadora,
        @NotNull @Future LocalDate fechaVencimiento,
        @NotNull @DecimalMin("0.0") @DecimalMax("100.0") Double puntaje) {
}
