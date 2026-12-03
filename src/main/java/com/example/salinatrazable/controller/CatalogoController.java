package com.example.salinatrazable.controller;

import com.example.salinatrazable.dto.AuditoriaResponse;
import com.example.salinatrazable.dto.ComunidadResponse;
import com.example.salinatrazable.dto.NotificacionResponse;
import com.example.salinatrazable.dto.PatronResponse;
import com.example.salinatrazable.dto.ResumenResponse;
import com.example.salinatrazable.patterns.observer.ObservadorMetricas;
import com.example.salinatrazable.patterns.observer.ObservadorNotificacion;
import com.example.salinatrazable.service.AuditoriaService;
import com.example.salinatrazable.service.CatalogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * API REST de catalogo, indicadores y auditoria.
 */
@RestController
@RequestMapping("/api")
@Tag(name = "Catalogo", description = "Comunidades, indicadores y patrones")
public class CatalogoController {

    /** Servicio de catalogo. */
    private final CatalogoService catalogoService;

    /** Servicio de auditoria. */
    private final AuditoriaService auditoriaService;

    /** Observador de notificaciones. */
    private final ObservadorNotificacion observadorNotificacion;

    /** Observador de metricas. */
    private final ObservadorMetricas observadorMetricas;

    /**
     * Crea el controlador.
     *
     * @param catalogoService servicio de catalogo
     * @param auditoriaService servicio de auditoria
     * @param observadorNotificacion observador que genera los avisos
     * @param observadorMetricas observador que cuenta los eventos
     */
    public CatalogoController(final CatalogoService catalogoService,
                              final AuditoriaService auditoriaService,
                              final ObservadorNotificacion observadorNotificacion,
                              final ObservadorMetricas observadorMetricas) {
        this.catalogoService = catalogoService;
        this.auditoriaService = auditoriaService;
        this.observadorNotificacion = observadorNotificacion;
        this.observadorMetricas = observadorMetricas;
    }

    /**
     * Lista las comunidades salineras.
     *
     * @return comunidades con su cantidad de familias
     */
    @GetMapping("/comunidades")
    @Operation(summary = "Lista las comunidades salineras")
    public List<ComunidadResponse> comunidades() {
        return catalogoService.listarComunidades();
    }

    /**
     * Devuelve los indicadores generales del sistema.
     *
     * @return resumen de contadores y patrones
     */
    @GetMapping("/resumen")
    @Operation(summary = "Indicadores generales del sistema")
    public ResumenResponse resumen() {
        return catalogoService.resumen();
    }

    /**
     * Describe los patrones de diseno aplicados.
     *
     * @return patrones con su categoria y clases participantes
     */
    @GetMapping("/patrones")
    @Operation(summary = "Patrones de diseno aplicados",
            description = "Devuelve los patrones implementados con el problema que resuelven y sus clases.")
    public List<PatronResponse> patrones() {
        return catalogoService.patrones();
    }

    /**
     * Devuelve los ultimos eventos de auditoria.
     *
     * @return bitacora de los ultimos veinte eventos
     */
    @GetMapping("/auditoria")
    @Operation(summary = "Ultimos eventos de auditoria")
    public List<AuditoriaResponse> auditoria() {
        return auditoriaService.ultimosEventos();
    }

    /**
     * Lista los avisos generados por el patrón Observer.
     *
     * @return avisos del más reciente al más antiguo
     */
    @GetMapping("/notificaciones")
    @Operation(summary = "Avisos generados por los observadores de lote",
            description = "Demuestra el patrón Observer: cada evento de lote genera avisos para la "
                    + "familia salinera y el distribuidor.")
    public List<NotificacionResponse> notificaciones() {
        return observadorNotificacion.ultimosAvisos();
    }

    /**
     * Devuelve el conteo de eventos por tipo.
     *
     * @return mapa con el total de eventos por tipo
     */
    @GetMapping("/metricas-eventos")
    @Operation(summary = "Conteo de eventos de lote por tipo")
    public Map<String, Integer> metricasEventos() {
        return observadorMetricas.resumen();
    }
}
