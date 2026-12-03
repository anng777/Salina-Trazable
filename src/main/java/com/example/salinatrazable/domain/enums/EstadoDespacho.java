package com.example.salinatrazable.domain.enums;

/**
 * Estados de un despacho de sellos o productos.
 */
public enum EstadoDespacho {

    /** El despacho fue programado y aun no sale del almacen. */
    PROGRAMADO,

    /** El despacho se encuentra en camino al destino. */
    EN_TRANSITO,

    /** El despacho fue recibido por el cliente. */
    ENTREGADO;
}
