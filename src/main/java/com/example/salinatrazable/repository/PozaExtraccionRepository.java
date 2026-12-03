package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.PozaExtraccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link PozaExtraccion}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface PozaExtraccionRepository extends JpaRepository<PozaExtraccion, Long> {

    /**
     * Busca una poza por su codigo.
     */
    Optional<PozaExtraccion> findByCodigo(String codigo);

    /**
     * Lista las pozas de una familia.
     */
    List<PozaExtraccion> findByFamiliaId(Long familiaId);
}
