package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.ControlCalidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de acceso a datos de {@link ControlCalidad}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface ControlCalidadRepository extends JpaRepository<ControlCalidad, Long> {

    /**
     * Lista los controles de un lote.
     */
    List<ControlCalidad> findByLoteId(Long loteId);
}
