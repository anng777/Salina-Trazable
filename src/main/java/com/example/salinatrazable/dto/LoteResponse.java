package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.salinatrazable.domain.enums.TipoSal;

/**
 * Datos de un lote devueltos por la API.
 *
 * @param id identificador del lote
 * @param codigoLote codigo unico del lote
 * @param poza poza de origen
 * @param familia familia productora
 * @param comunidad comunidad salinera
 * @param fechaProduccion fecha de produccion
 * @param fechaEnvasado fecha de envasado
 * @param cantidadKg cantidad en kilogramos
 * @param tipoSal variedad de sal
 * @param estado estado del lote
 * @param productos cantidad de productos registrados
 * @param certificadoVigente indica si el certificado gourmet esta vigente
 */
@Schema(description = "Datos de un lote de sal artesanal")
public record LoteResponse(Long id, String codigoLote, String poza, String familia, String comunidad,
                           LocalDate fechaProduccion, LocalDate fechaEnvasado, BigDecimal cantidadKg,
                           TipoSal tipoSal, String estado, long productos, boolean certificadoVigente) {
}
