package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.Despacho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link Despacho}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface DespachoRepository extends JpaRepository<Despacho, Long> {

    /**
     * Busca el despacho de un pedido.
     */
    Optional<Despacho> findByPedidoId(Long pedidoId);
}
