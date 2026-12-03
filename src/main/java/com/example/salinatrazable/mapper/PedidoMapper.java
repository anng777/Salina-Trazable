package com.example.salinatrazable.mapper;

import com.example.salinatrazable.domain.Despacho;
import com.example.salinatrazable.domain.PedidoSello;
import com.example.salinatrazable.dto.PedidoResponse;

/**
 * Convierte entidades {@link PedidoSello} en DTOs de respuesta.
 */
public final class PedidoMapper {

    private PedidoMapper() {
    }

    /**
     * Convierte un pedido en su DTO de respuesta.
     *
     * @param pedido pedido a convertir
     * @return DTO con los datos del pedido y de su despacho
     */
    public static PedidoResponse toResponse(final PedidoSello pedido) {
        Despacho despacho = pedido.getDespacho();
        return new PedidoResponse(
                pedido.getId(),
                pedido.getNumeroPedido(),
                pedido.getCliente().getNombre(),
                pedido.getCliente().getTipoCliente().name(),
                pedido.getEstado().name(),
                pedido.getTotal(),
                pedido.getDetalles().size(),
                despacho == null ? null : despacho.getNumeroGuia(),
                despacho == null ? null : despacho.getEstado().name());
    }
}
