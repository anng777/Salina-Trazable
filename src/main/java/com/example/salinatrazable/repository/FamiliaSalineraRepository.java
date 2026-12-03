package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.FamiliaSalinera;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link FamiliaSalinera}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface FamiliaSalineraRepository extends JpaRepository<FamiliaSalinera, Long> {

    /**
     * Busca una familia por su codigo.
     */
    Optional<FamiliaSalinera> findByCodigoFamiliar(String codigoFamiliar);

    /**
     * Lista las familias de una comunidad.
     */
    List<FamiliaSalinera> findByComunidadId(Long comunidadId);

    /**
     * Cuenta las familias activas.
     */
    long countByActivaTrue();
}
