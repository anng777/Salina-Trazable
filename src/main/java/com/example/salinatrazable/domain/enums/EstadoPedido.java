package com.example.salinatrazable.domain.enums;

/**
 * Estados por los que pasa un pedido de sellos.
 */
public enum EstadoPedido {

    /** El pedido fue registrado por el cliente. */
    SOLICITADO,

    /** El pedido fue aprobado para produccion. */
    APROBADO,

    /** Los sellos se estan generando y adhiriendo. */
    EN_PREPARACION,

    /** El pedido fue atendido y genera un despacho. */
    ATENDIDO,

    /** El pedido fue cancelado por el cliente. */
    CANCELADO;
}
