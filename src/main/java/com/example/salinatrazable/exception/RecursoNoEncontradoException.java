package com.example.salinatrazable.exception;

/**
 * Excepcion que se lanza cuando se busca una entidad del dominio que no existe.
 * El manejador global la traduce a una respuesta HTTP 404.
 */
public class RecursoNoEncontradoException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepcion indicando el recurso y el identificador buscado.
     *
     * @param recurso nombre del recurso (por ejemplo, lote)
     * @param identificador valor buscado
     */
    public RecursoNoEncontradoException(final String recurso, final Object identificador) {
        super(String.format("No se encontró %s con identificador %s", recurso, identificador));
    }
}
