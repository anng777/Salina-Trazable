package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
/**
 * Datos de un sello QR devueltos por la API.
 *
 * @param id identificador del sello
 * @param codigoSello codigo legible
 * @param token token del QR
 * @param urlVerificacion URL publica de verificacion
 * @param tipoSello tipo de sello
 * @param estado estado actual
 * @param escaneos cantidad de escaneos
 * @param producto codigo del producto asociado
 * @param lote codigo del lote asociado
 */
@Schema(description = "Datos de un sello de seguridad QR")
public record SelloResponse(Long id, String codigoSello, String token, String urlVerificacion,
                            String tipoSello, String estado, int escaneos, String producto, String lote) {
}
