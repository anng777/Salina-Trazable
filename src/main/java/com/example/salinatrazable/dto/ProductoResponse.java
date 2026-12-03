package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Datos de un producto envasado.
 *
 * @param id identificador del producto
 * @param codigoProducto codigo unico del producto
 * @param tipo presentacion (FRASCO o SACO)
 * @param pesoGramos peso en gramos
 * @param lote codigo del lote al que pertenece
 * @param sello codigo del sello si ya fue emitido, o nulo si aun no tiene
 */
@Schema(description = "Producto envasado de un lote")
public record ProductoResponse(Long id, String codigoProducto, String tipo, Integer pesoGramos,
                               String lote, String sello) {
}
