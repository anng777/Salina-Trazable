package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.enums.EstadoLote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link LoteSalArtesanal}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface LoteSalArtesanalRepository extends JpaRepository<LoteSalArtesanal, Long> {

    /**
     * Busca un lote por su codigo.
     */
    Optional<LoteSalArtesanal> findByCodigoLote(String codigoLote);

    /**
     * Lista los lotes del mas reciente al mas antiguo.
     */
    List<LoteSalArtesanal> findAllByOrderByFechaProduccionDesc();

    /**
     * Lista los lotes de una poza.
     */
    List<LoteSalArtesanal> findByPozaId(Long pozaId);

    /**
     * Indica si ya existe el codigo de lote.
     */
    boolean existsByCodigoLote(String codigoLote);

    /**
     * Cuenta los lotes en un estado determinado.
     */
    long countByEstado(EstadoLote estado);
}
