package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.RegistroAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de acceso a datos de {@link RegistroAuditoria}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface RegistroAuditoriaRepository extends JpaRepository<RegistroAuditoria, Long> {

    /**
     * Devuelve los ultimos veinte eventos.
     */
    List<RegistroAuditoria> findTop20ByOrderByFechaEventoDesc();
}
