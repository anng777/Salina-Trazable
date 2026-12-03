package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Aviso generado por un observador de eventos de lote.
 *
 * @param origen observador que generó el aviso
 * @param mensaje contenido del aviso
 * @param fecha momento en que se generó
 */
@Schema(description = "Aviso generado por el patrón Observer")
public record NotificacionResponse(String origen, String mensaje, LocalDateTime fecha) {
}
