package com.example.salinatrazable.service.impl;

import com.example.salinatrazable.domain.RegistroAuditoria;
import com.example.salinatrazable.domain.enums.TipoEvento;
import com.example.salinatrazable.dto.AuditoriaResponse;
import com.example.salinatrazable.repository.RegistroAuditoriaRepository;
import com.example.salinatrazable.service.AuditoriaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementacion del servicio de auditoria.
 *
 * <p>Toda operacion relevante del sistema deja un registro con tipo de evento, descripcion,
 * usuario, entidad afectada y referencia. Esa bitacora sustenta la trazabilidad exigida al
 * proyecto.</p>
 */
@Service
public class AuditoriaServiceImpl implements AuditoriaService {

    /** Usuario tecnico usado cuando la accion la origina el propio sistema. */
    private static final String USUARIO_SISTEMA = "sistema";

    /** Repositorio de la bitacora. */
    private final RegistroAuditoriaRepository auditoriaRepository;

    /**
     * Crea el servicio.
     *
     * @param auditoriaRepository repositorio de auditoria
     */
    public AuditoriaServiceImpl(final RegistroAuditoriaRepository auditoriaRepository) {
        this.auditoriaRepository = auditoriaRepository;
    }

    @Override
    @Transactional
    public void registrar(final TipoEvento tipo, final String descripcion, final String entidadAfectada,
                          final Long referenciaId) {
        RegistroAuditoria registro = new RegistroAuditoria(tipo, descripcion, USUARIO_SISTEMA,
                entidadAfectada, referenciaId);
        auditoriaRepository.save(registro);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditoriaResponse> ultimosEventos() {
        return auditoriaRepository.findTop20ByOrderByFechaEventoDesc().stream()
                .map(registro -> new AuditoriaResponse(registro.getId(), registro.getFechaEvento(),
                        registro.getTipoEvento().name(), registro.getDescripcion(),
                        registro.getEntidadAfectada()))
                .toList();
    }
}
