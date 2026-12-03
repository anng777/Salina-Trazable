package com.example.salinatrazable.web;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Manejo de errores HTTP a nivel de contenedor.
 *
 * <p>Sustituye la pagina "Whitelabel" de Spring Boot por una respuesta JSON clara. Cuando se
 * solicita una ruta que no existe, se devuelve un {@link ProblemDetail} con el estado
 * correspondiente y la lista de rutas utiles, en lugar de una pagina de error generica.</p>
 *
 * <p>Se marca como {@link Hidden} para que no aparezca en la documentacion de la API: es un
 * detalle tecnico, no un endpoint de negocio.</p>
 */
@Hidden
@RestController
public class ErrorApiController implements ErrorController {

    /** Mensaje con las rutas principales de la aplicacion. */
    private static final String AYUDA =
            "Rutas disponibles: /swagger-ui.html (documentacion), /api/resumen, /api/lotes, "
                    + "/api/sellos, /api/verificacion/{token}, /api/trazabilidad/lote-completo.";

    /**
     * Construye la respuesta de error para cualquier ruta no atendida.
     *
     * @param request peticion que produjo el error
     * @return detalle del problema con el estado HTTP correspondiente
     */
    @RequestMapping("/error")
    public ResponseEntity<ProblemDetail> manejarError(final HttpServletRequest request) {
        Object codigo = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        int estado = codigo == null ? HttpStatus.INTERNAL_SERVER_ERROR.value()
                : Integer.parseInt(codigo.toString());
        HttpStatus http = HttpStatus.resolve(estado);
        HttpStatus definitivo = http == null ? HttpStatus.INTERNAL_SERVER_ERROR : http;
        Object ruta = request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);

        String detalle = definitivo == HttpStatus.NOT_FOUND
                ? "La ruta " + ruta + " no existe. " + AYUDA
                : "No se pudo procesar la solicitud. " + AYUDA;
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(definitivo, detalle);
        problema.setTitle(definitivo == HttpStatus.NOT_FOUND
                ? "Recurso no encontrado" : "Error al procesar la solicitud");
        problema.setProperty("ruta", ruta == null ? "desconocida" : ruta.toString());
        return ResponseEntity.status(definitivo).body(problema);
    }
}
