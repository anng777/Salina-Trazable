package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

/**
 * Evento de auditoria devuelto por la API.
 *
 * @param id identificador del evento
 * @param fechaEvento fecha y hora del evento
 * @param tipoEvento tipo de evento
 * @param descripcion descripcion del evento
 * @param entidadAfectada entidad afectada
 */
@Schema(description = "Evento registrado en la bitacora de auditoria")
public record AuditoriaResponse(Long id, LocalDateTime fechaEvento, String tipoEvento,
                                String descripcion, String entidadAfectada) {
}
