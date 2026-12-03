package com.example.salinatrazable.mapper;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.dto.SelloResponse;

/**
 * Convierte entidades {@link SelloSeguridadQR} en DTOs de respuesta.
 */
public final class SelloMapper {

    private SelloMapper() {
    }

    /**
     * Convierte un sello en su DTO de respuesta.
     *
     * @param sello sello a convertir
     * @return DTO con los datos del sello y su producto
     */
    public static SelloResponse toResponse(final SelloSeguridadQR sello) {
        ProductoSal producto = sello.getProducto();
        return new SelloResponse(
                sello.getId(),
                sello.getCodigoSello(),
                sello.getToken(),
                sello.getUrlVerificacion(),
                sello.getTipoSello().name(),
                sello.getEstado().name(),
                sello.getEscaneos(),
                producto == null ? null : producto.getCodigoProducto(),
                producto == null || producto.getLote() == null ? null : producto.getLote().getCodigoLote());
    }
}
