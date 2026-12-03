package com.example.salinatrazable.controller;

import com.example.salinatrazable.dto.LoteCompletoResponse;
import com.example.salinatrazable.dto.SolicitudLoteCompleto;
import com.example.salinatrazable.patterns.facade.TrazabilidadFacade;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API del proceso completo de trazabilidad, expuesta mediante la fachada.
 */
@RestController
@RequestMapping("/api/trazabilidad")
@Tag(name = "Trazabilidad", description = "Proceso completo: lote, control, certificado, producto y sello")
public class TrazabilidadController {

    /** Fachada del proceso de trazabilidad. */
    private final TrazabilidadFacade trazabilidadFacade;

    /**
     * Crea el controlador.
     *
     * @param trazabilidadFacade fachada del proceso
     */
    public TrazabilidadController(final TrazabilidadFacade trazabilidadFacade) {
        this.trazabilidadFacade = trazabilidadFacade;
    }

    /**
     * Ejecuta el proceso completo en una sola solicitud.
     *
     * @param solicitud datos del proceso
     * @return resumen con lote, producto y sello generado
     */
    @PostMapping("/lote-completo")
    @Operation(summary = "Ejecuta el proceso completo de trazabilidad",
            description = "Aplica el patrón Facade: registra el lote, su control de calidad, la "
                    + "certificación, el envasado del frasco y la emisión del sello QR en una sola operación.")
    public ResponseEntity<LoteCompletoResponse> registrarLoteCompleto(
            @Valid @RequestBody final SolicitudLoteCompleto solicitud) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(trazabilidadFacade.registrarLoteCertificado(solicitud));
    }
}
