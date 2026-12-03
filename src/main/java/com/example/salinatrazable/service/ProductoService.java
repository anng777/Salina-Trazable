package com.example.salinatrazable.service;

import com.example.salinatrazable.dto.CrearProductoRequest;
import com.example.salinatrazable.dto.ProductoResponse;

import java.util.List;

/**
 * Servicio de envasado: convierte un lote de sal en productos comerciales.
 *
 * <p>El envasado es el paso intermedio entre el lote y el sello QR: sin producto no existe
 * nada que sellar, porque el sello se adhiere a un frasco o a un saco concreto.</p>
 */
public interface ProductoService {

    /**
     * Envasa un lote en la presentacion indicada.
     *
     * @param loteId identificador del lote
     * @param request datos del envase
     * @return producto envasado, aun sin sello
     */
    ProductoResponse envasar(Long loteId, CrearProductoRequest request);

    /**
     * Lista todos los productos envasados.
     *
     * @return productos registrados
     */
    List<ProductoResponse> listar();

    /**
     * Lista los productos de un lote.
     *
     * @param loteId identificador del lote
     * @return productos del lote
     */
    List<ProductoResponse> listarPorLote(Long loteId);
}
