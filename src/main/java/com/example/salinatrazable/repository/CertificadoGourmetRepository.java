package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.CertificadoGourmet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link CertificadoGourmet}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface CertificadoGourmetRepository extends JpaRepository<CertificadoGourmet, Long> {

    /**
     * Busca el certificado de un lote.
     */
    Optional<CertificadoGourmet> findByLoteId(Long loteId);
}
