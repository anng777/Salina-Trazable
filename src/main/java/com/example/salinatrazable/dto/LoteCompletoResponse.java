package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Resultado del proceso completo de trazabilidad ejecutado por el Facade.
 *
 * @param codigoLote código del lote registrado
 * @param estadoLote estado final del lote
 * @param codigoProducto código del frasco envasado
 * @param codigoSello código legible del sello emitido
 * @param token token del QR
 * @param urlVerificacion URL pública de verificación
 */
@Schema(description = "Resultado del proceso completo de trazabilidad")
public record LoteCompletoResponse(String codigoLote, String estadoLote, String codigoProducto,
                                   String codigoSello, String token, String urlVerificacion) {
}
