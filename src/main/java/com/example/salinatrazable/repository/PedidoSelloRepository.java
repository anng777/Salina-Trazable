package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.PedidoSello;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link PedidoSello}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface PedidoSelloRepository extends JpaRepository<PedidoSello, Long> {

    /**
     * Busca un pedido por su numero.
     */
    Optional<PedidoSello> findByNumeroPedido(String numeroPedido);

    /**
     * Lista los pedidos del mas reciente al mas antiguo.
     */
    List<PedidoSello> findAllByOrderByFechaSolicitudDesc();
}
