package com.example.salinatrazable.service;

import com.example.salinatrazable.dto.CertificadoRequest;
import com.example.salinatrazable.dto.ControlCalidadRequest;
import com.example.salinatrazable.dto.CrearLoteRequest;
import com.example.salinatrazable.dto.LoteResponse;

import java.util.List;

/**
 * Servicio de gestion de lotes: registro, control de calidad y certificacion.
 */
public interface LoteService {

    /**
     * Registra un nuevo lote en una poza activa.
     *
     * @param request datos del lote
     * @return lote registrado
     */
    LoteResponse crear(CrearLoteRequest request);

    /**
     * Lista todos los lotes registrados.
     *
     * @return lotes del mas reciente al mas antiguo
     */
    List<LoteResponse> listar();

    /**
     * Obtiene un lote por su identificador.
     *
     * @param id identificador del lote
     * @return datos del lote
     */
    LoteResponse obtener(Long id);

    /**
     * Registra un control de calidad y actualiza el estado del lote.
     *
     * @param id identificador del lote
     * @param request datos del control
     * @return lote actualizado
     */
    LoteResponse registrarControl(Long id, ControlCalidadRequest request);

    /**
     * Certifica un lote como gourmet.
     *
     * @param id identificador del lote
     * @param request datos del certificado
     * @return lote certificado
     */
    LoteResponse certificar(Long id, CertificadoRequest request);
}
