package com.example.salinatrazable.mapper;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.dto.ProductoResponse;

/**
 * Convierte entidades {@link ProductoSal} en DTOs de respuesta.
 */
public final class ProductoMapper {

    private ProductoMapper() {
    }

    /**
     * Convierte un producto en su DTO de respuesta.
     *
     * @param producto producto a convertir
     * @return DTO con el lote y el sello asociados
     */
    public static ProductoResponse toResponse(final ProductoSal producto) {
        return new ProductoResponse(
                producto.getId(),
                producto.getCodigoProducto(),
                producto.getTipoProducto().name(),
                producto.getPesoGramos(),
                producto.getLote() == null ? null : producto.getLote().getCodigoLote(),
                producto.getSello() == null ? null : producto.getSello().getCodigoSello());
    }
}
