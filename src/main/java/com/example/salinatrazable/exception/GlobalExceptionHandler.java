package com.example.salinatrazable.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Manejo global de errores de la API.
 *
 * <p>Traduce las excepciones del dominio a respuestas {@link ProblemDetail} con el codigo
 * HTTP correcto, evitando repetir bloques try/catch en los controladores.</p>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Responde 404 cuando el recurso solicitado no existe.
     *
     * @param excepcion excepcion de recurso no encontrado
     * @return detalle del problema con estado 404
     */
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ProblemDetail manejarNoEncontrado(final RecursoNoEncontradoException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                excepcion.getMessage());
        problema.setTitle("Recurso no encontrado");
        return problema;
    }

    /**
     * Responde 409 cuando se incumple una regla de negocio.
     *
     * @param excepcion excepcion de regla de negocio
     * @return detalle del problema con estado 409
     */
    @ExceptionHandler(ReglaNegocioException.class)
    public ProblemDetail manejarReglaNegocio(final ReglaNegocioException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                excepcion.getMessage());
        problema.setTitle("Regla de negocio incumplida");
        return problema;
    }

    /**
     * Responde 400 cuando fallan las validaciones de los DTOs.
     *
     * @param excepcion excepcion de validacion
     * @return detalle del problema con los errores por campo
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail manejarValidacion(final MethodArgumentNotValidException excepcion) {
        Map<String, String> errores = new LinkedHashMap<>();
        excepcion.getBindingResult().getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage()));
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                "La solicitud contiene datos inválidos");
        problema.setTitle("Error de validación");
        problema.setProperty("errores", errores);
        return problema;
    }
}
