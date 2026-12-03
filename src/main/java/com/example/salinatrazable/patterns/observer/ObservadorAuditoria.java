package com.example.salinatrazable.patterns.observer;

import com.example.salinatrazable.service.AuditoriaService;
import org.springframework.stereotype.Component;

/**
 * Observador que deja constancia de cada evento en la bitácora de auditoría.
 */
@Component
public class ObservadorAuditoria implements ObservadorLote {

    /** Servicio de auditoría. */
    private final AuditoriaService auditoriaService;

    /**
     * Crea el observador.
     *
     * @param auditoriaService servicio que escribe la bitácora
     */
    public ObservadorAuditoria(final AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @Override
    public void actualizar(final EventoLote evento) {
        auditoriaService.registrar(evento.tipo(), evento.descripcion(), "LoteSalArtesanal",
                evento.loteId());
    }

    @Override
    public String getNombre() {
        return "ObservadorAuditoria";
    }
}
