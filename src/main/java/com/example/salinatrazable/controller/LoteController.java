package com.example.salinatrazable.controller;

import com.example.salinatrazable.dto.CertificadoRequest;
import com.example.salinatrazable.dto.ControlCalidadRequest;
import com.example.salinatrazable.dto.CrearLoteRequest;
import com.example.salinatrazable.dto.LoteResponse;
import com.example.salinatrazable.service.LoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * API REST de gestion de lotes de sal artesanal.
 */
@RestController
@RequestMapping("/api/lotes")
@Tag(name = "Lotes", description = "Registro, control de calidad y certificacion de lotes")
public class LoteController {

    /** Servicio de lotes. */
    private final LoteService loteService;

    /**
     * Crea el controlador.
     *
     * @param loteService servicio de lotes
     */
    public LoteController(final LoteService loteService) {
        this.loteService = loteService;
    }

    /**
     * Registra un lote y genera su codigo con el Singleton.
     *
     * @param request datos del lote
     * @return lote registrado con estado 201
     */
    @PostMapping
    @Operation(summary = "Registra un lote de sal",
            description = "Valida que la poza este activa y genera el codigo unico del lote "
                    + "con el Singleton GeneradorCodigos.")
    public ResponseEntity<LoteResponse> crear(@Valid @RequestBody final CrearLoteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loteService.crear(request));
    }

    /**
     * Lista los lotes registrados.
     *
     * @return lotes del mas reciente al mas antiguo
     */
    @GetMapping
    @Operation(summary = "Lista los lotes registrados")
    public List<LoteResponse> listar() {
        return loteService.listar();
    }

    /**
     * Obtiene un lote por identificador.
     *
     * @param id identificador del lote
     * @return datos del lote
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtiene un lote por su identificador")
    public LoteResponse obtener(@PathVariable final Long id) {
        return loteService.obtener(id);
    }

    /**
     * Registra un control de calidad del lote.
     *
     * @param id identificador del lote
     * @param request datos del control
     * @return lote actualizado
     */
    @PostMapping("/{id}/controles")
    @Operation(summary = "Registra un control de calidad",
            description = "Un nivel C rechaza el lote; un nivel A o B lo deja listo para certificacion.")
    public LoteResponse registrarControl(@PathVariable final Long id,
                                         @Valid @RequestBody final ControlCalidadRequest request) {
        return loteService.registrarControl(id, request);
    }

    /**
     * Certifica un lote como gourmet.
     *
     * @param id identificador del lote
     * @param request datos del certificado
     * @return lote certificado
     */
    @PostMapping("/{id}/certificado")
    @Operation(summary = "Certifica un lote gourmet",
            description = "Exige que el lote tenga un control de calidad aprobado y genera el "
                    + "numero de certificado con el Singleton.")
    public LoteResponse certificar(@PathVariable final Long id,
                                   @Valid @RequestBody final CertificadoRequest request) {
        return loteService.certificar(id, request);
    }
}
