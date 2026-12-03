package com.example.salinatrazable.service;

import com.example.salinatrazable.domain.enums.TipoEvento;
import com.example.salinatrazable.dto.AuditoriaResponse;

import java.util.List;

/**
 * Servicio de registro de auditoria: centraliza la bitacora del sistema.
 */
public interface AuditoriaService {

    /**
     * Registra un evento en la bitacora.
     *
     * @param tipo tipo de evento
     * @param descripcion descripcion del evento
     * @param entidadAfectada entidad afectada
     * @param referenciaId identificador de la entidad afectada
     */
    void registrar(TipoEvento tipo, String descripcion, String entidadAfectada, Long referenciaId);

    /**
     * Devuelve los ultimos eventos registrados.
     *
     * @return eventos del mas reciente al mas antiguo
     */
    List<AuditoriaResponse> ultimosEventos();
}
