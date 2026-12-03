package com.example.salinatrazable.domain.enums;

/**
 * Tipo de evento almacenado en la bitacora de auditoria.
 */
public enum TipoEvento {

    /** Se registro un lote de sal. */
    REGISTRO_LOTE,

    /** Se genero un sello QR. */
    GENERACION_SELLO,

    /** Un consumidor verifico un sello. */
    VERIFICACION,

    /** Se registro o atendio un pedido de sellos. */
    PEDIDO,

    /** Se registro o actualizo un despacho. */
    DESPACHO,

    /** Se registro un control de calidad. */
    CONTROL_CALIDAD,

    /** Se certifico un lote como gourmet. */
    CERTIFICACION;
}
