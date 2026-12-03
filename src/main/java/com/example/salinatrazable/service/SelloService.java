package com.example.salinatrazable.service;

import com.example.salinatrazable.dto.GenerarSelloRequest;
import com.example.salinatrazable.dto.SelloResponse;

import java.util.List;

/**
 * Servicio de generacion y consulta de sellos QR.
 */
public interface SelloService {

    /**
     * Genera un sello QR para un producto usando la fabrica de sellos.
     *
     * @param request datos del sello a generar
     * @return sello generado
     */
    SelloResponse generar(GenerarSelloRequest request);

    /**
     * Lista los sellos emitidos.
     *
     * @return sellos emitidos
     */
    List<SelloResponse> listar();

    /**
     * Busca un sello por el token del QR.
     *
     * @param token token del sello
     * @return datos del sello
     */
    SelloResponse obtenerPorToken(String token);
}
