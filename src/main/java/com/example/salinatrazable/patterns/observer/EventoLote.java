package com.example.salinatrazable.patterns.observer;

import com.example.salinatrazable.domain.enums.TipoEvento;

import java.time.LocalDateTime;

/**
 * Evento del ciclo de vida de un lote, publicado a los observadores registrados.
 *
 * @param tipo tipo de evento ocurrido
 * @param codigoLote código del lote afectado
 * @param loteId identificador interno del lote
 * @param descripcion descripción legible del evento
 * @param fecha momento en que ocurrió
 */
public record EventoLote(TipoEvento tipo, String codigoLote, Long loteId, String descripcion,
                         LocalDateTime fecha) {

    /**
     * Crea un evento con la fecha actual.
     *
     * @param tipo tipo de evento
     * @param codigoLote código del lote
     * @param loteId identificador del lote
     * @param descripcion descripción del evento
     * @return evento listo para publicar
     */
    public static EventoLote de(final TipoEvento tipo, final String codigoLote, final Long loteId,
                                final String descripcion) {
        return new EventoLote(tipo, codigoLote, loteId, descripcion, LocalDateTime.now());
    }
}
