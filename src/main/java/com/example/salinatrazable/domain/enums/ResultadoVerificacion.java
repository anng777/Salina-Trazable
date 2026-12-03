package com.example.salinatrazable.domain.enums;

/**
 * Resultado de una verificacion realizada por el consumidor.
 */
public enum ResultadoVerificacion {

    /** El sello existe, esta activo y corresponde a un lote certificado. */
    AUTENTICO,

    /** El sello existe pero presenta indicios de copia o reutilizacion. */
    SOSPECHOSO,

    /** El token no corresponde a ningun sello emitido. */
    NO_ENCONTRADO,

    /** El sello consultado fue anulado por la familia salinera. */
    ANULADO;
}
