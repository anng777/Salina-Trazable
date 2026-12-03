package com.example.salinatrazable.exception;

/**
 * Excepcion de negocio que se lanza cuando una operacion viola una regla del dominio,
 * por ejemplo generar un sello para un lote rechazado o certificar un lote sin control.
 */
public class ReglaNegocioException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepcion con un mensaje descriptivo.
     *
     * @param mensaje detalle de la regla incumplida
     */
    public ReglaNegocioException(final String mensaje) {
        super(mensaje);
    }
}
