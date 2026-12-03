package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.EstadoSello;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link SelloSeguridadQR}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface SelloSeguridadQRRepository extends JpaRepository<SelloSeguridadQR, Long> {

    /**
     * Busca un sello por el token del QR.
     */
    Optional<SelloSeguridadQR> findByToken(String token);

    /**
     * Lista los sellos de un lote.
     */
    List<SelloSeguridadQR> findByProductoLoteId(Long loteId);

    /**
     * Cuenta los sellos en un estado determinado.
     */
    long countByEstado(EstadoSello estado);
}
