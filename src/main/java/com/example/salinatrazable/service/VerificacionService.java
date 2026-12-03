package com.example.salinatrazable.service;

import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;

/**
 * Servicio de verificacion publica de sellos QR.
 */
public interface VerificacionService {

    /**
     * Verifica un token de sello QR.
     *
     * @param token token contenido en el QR
     * @param canal canal desde el que se consulta
     * @param direccionIp direccion IP del consumidor
     * @return resultado de la verificacion
     */
    ResultadoVerificacionDTO verificar(String token, CanalVerificacion canal, String direccionIp);
}
