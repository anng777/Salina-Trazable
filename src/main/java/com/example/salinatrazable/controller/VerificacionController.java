package com.example.salinatrazable.controller;

import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;
import com.example.salinatrazable.service.VerificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * API publica de verificacion de sellos QR.
 *
 * <p>Es el endpoint que se abre cuando el consumidor escanea el QR. Su respuesta muestra el
 * resultado de la cadena de decoradores en el campo {@code validaciones}.</p>
 */
@RestController
@Tag(name = "Verificacion", description = "Verificacion publica para el consumidor")
public class VerificacionController {

    /** Servicio de verificacion. */
    private final VerificacionService verificacionService;

    /**
     * Crea el controlador.
     *
     * @param verificacionService servicio de verificacion
     */
    public VerificacionController(final VerificacionService verificacionService) {
        this.verificacionService = verificacionService;
    }

    /**
     * Verifica un sello QR (endpoint principal).
     *
     * @param token token del sello
     * @param canal canal de la consulta
     * @param direccionIp IP de origen enviada por el cliente
     * @return resultado de la verificacion
     */
    @GetMapping("/api/verificacion/{token}")
    @Operation(summary = "Verifica un sello QR",
            description = "Aplica la cadena Decorator: valida el certificado gourmet, detecta reuso del "
                    + "sello y registra la auditoria. El campo validaciones muestra que decoradores actuaron.")
    public ResultadoVerificacionDTO verificar(
            @PathVariable final String token,
            @RequestParam(defaultValue = "WEB_MOVIL") final CanalVerificacion canal,
            @RequestHeader(value = "X-Forwarded-For", required = false) final String direccionIp) {
        return verificacionService.verificar(token, canal, direccionIp);
    }

    /**
     * Verifica un sello QR usando la URL impresa en el codigo.
     *
     * @param token token del sello
     * @return resultado de la verificacion
     */
    @GetMapping("/verificar/{token}")
    @Operation(summary = "Verifica un sello desde la URL impresa en el QR")
    public ResultadoVerificacionDTO verificarDesdeQr(@PathVariable final String token) {
        return verificacionService.verificar(token, CanalVerificacion.WEB_MOVIL, null);
    }
}
