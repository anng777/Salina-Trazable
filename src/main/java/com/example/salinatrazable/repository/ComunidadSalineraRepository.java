package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.ComunidadSalinera;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link ComunidadSalinera}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface ComunidadSalineraRepository extends JpaRepository<ComunidadSalinera, Long> {

    /**
     * Lista las comunidades ordenadas por nombre.
     */
    List<ComunidadSalinera> findAllByOrderByNombreAsc();

    /**
     * Busca una comunidad por su nombre.
     */
    Optional<ComunidadSalinera> findByNombre(String nombre);
}
