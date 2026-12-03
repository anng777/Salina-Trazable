package com.example.salinatrazable.controller;

import com.example.salinatrazable.dto.GenerarSelloRequest;
import com.example.salinatrazable.dto.SelloResponse;
import com.example.salinatrazable.service.QrService;
import com.example.salinatrazable.service.SelloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * API REST de sellos de seguridad QR.
 */
@RestController
@RequestMapping("/api/sellos")
@Tag(name = "Sellos", description = "Generacion y consulta de sellos QR")
public class SelloController {

    /** Servicio de sellos. */
    private final SelloService selloService;

    /** Servicio de generacion de imagenes QR. */
    private final QrService qrService;

    /**
     * Crea el controlador.
     *
     * @param selloService servicio de sellos
     * @param qrService servicio de imagenes QR
     */
    public SelloController(final SelloService selloService, final QrService qrService) {
        this.selloService = selloService;
        this.qrService = qrService;
    }

    /**
     * Genera un sello QR usando la fabrica de sellos.
     *
     * @param request datos del sello
     * @return sello generado con estado 201
     */
    @PostMapping
    @Operation(summary = "Genera un sello QR",
            description = "La fabrica (patron Factory Method) selecciona el creador adecuado segun el "
                    + "tipo de sello: ESTANDAR, GOURMET o GRANEL.")
    public ResponseEntity<SelloResponse> generar(@Valid @RequestBody final GenerarSelloRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(selloService.generar(request));
    }

    /**
     * Lista los sellos emitidos.
     *
     * @return sellos emitidos
     */
    @GetMapping
    @Operation(summary = "Lista los sellos emitidos")
    public List<SelloResponse> listar() {
        return selloService.listar();
    }

    /**
     * Consulta un sello por su token.
     *
     * @param token token del sello
     * @return datos del sello
     */
    @GetMapping("/{token}")
    @Operation(summary = "Consulta un sello por su token")
    public SelloResponse obtener(@PathVariable final String token) {
        return selloService.obtenerPorToken(token);
    }

    /**
     * Devuelve la imagen PNG del codigo QR del sello.
     *
     * @param token token del sello
     * @return imagen PNG del QR
     */
    @GetMapping(value = "/{token}/qr", produces = MediaType.IMAGE_PNG_VALUE)
    @Operation(summary = "Descarga la imagen PNG del QR",
            description = "Convierte la URL de verificacion del sello en una imagen lista para imprimir "
                    + "en la etiqueta del producto.")
    public ResponseEntity<byte[]> qr(@PathVariable final String token) {
        SelloResponse sello = selloService.obtenerPorToken(token);
        byte[] imagen = qrService.generarPng(sello.urlVerificacion(), 320);
        return ResponseEntity.ok()
                .header(HttpHeaders.CACHE_CONTROL, "max-age=3600")
                .contentType(MediaType.IMAGE_PNG)
                .body(imagen);
    }
}
