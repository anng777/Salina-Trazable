package com.example.salinatrazable.service;

import com.example.salinatrazable.dto.ComunidadResponse;
import com.example.salinatrazable.dto.PatronResponse;
import com.example.salinatrazable.dto.ResumenResponse;

import java.util.List;

/**
 * Servicio de consultas de catalogo e indicadores del sistema.
 */
public interface CatalogoService {

    /**
     * Lista las comunidades salineras registradas.
     *
     * @return comunidades con su cantidad de familias
     */
    List<ComunidadResponse> listarComunidades();

    /**
     * Calcula los indicadores generales del sistema.
     *
     * @return resumen con contadores y patrones aplicados
     */
    ResumenResponse resumen();

    /**
     * Describe los patrones de diseno aplicados en el proyecto.
     *
     * @return patrones con categoria y clases participantes
     */
    List<PatronResponse> patrones();
}
