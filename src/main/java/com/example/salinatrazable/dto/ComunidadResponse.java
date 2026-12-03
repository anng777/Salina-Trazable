package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
/**
 * Datos de una comunidad salinera.
 *
 * @param id identificador de la comunidad
 * @param nombre nombre de la comunidad
 * @param distrito distrito de ubicacion
 * @param provincia provincia de ubicacion
 * @param region region de ubicacion
 * @param altitudMsnm altitud en metros sobre el nivel del mar
 * @param familias cantidad de familias registradas
 */
@Schema(description = "Datos de una comunidad salinera")
public record ComunidadResponse(Long id, String nombre, String distrito, String provincia,
                                String region, Integer altitudMsnm, int familias) {
}
