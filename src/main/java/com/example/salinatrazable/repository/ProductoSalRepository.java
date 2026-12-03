package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.ProductoSal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link ProductoSal}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface ProductoSalRepository extends JpaRepository<ProductoSal, Long> {

    /**
     * Busca un producto por su codigo.
     */
    Optional<ProductoSal> findByCodigoProducto(String codigoProducto);

    /**
     * Lista los productos de un lote.
     */
    List<ProductoSal> findByLoteId(Long loteId);
}
