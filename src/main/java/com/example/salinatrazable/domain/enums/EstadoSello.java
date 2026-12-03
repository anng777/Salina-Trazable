package com.example.salinatrazable.domain.enums;

/**
 * Estado de un sello de seguridad QR.
 */
public enum EstadoSello {

    /** El sello fue emitido pero aun no se adhiere al producto. */
    GENERADO,

    /** El sello esta adherido y puede ser verificado por el consumidor. */
    ACTIVO,

    /** El sello fue anulado por perdida, rotura o sospecha de copia. */
    ANULADO;
}
