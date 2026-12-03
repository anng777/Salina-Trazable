package com.example.salinatrazable.domain.enums;

/**
 * Estado del ciclo de vida de un lote de sal artesanal.
 */
public enum EstadoLote {

    /** El lote fue registrado por la familia salinera y espera control. */
    REGISTRADO,

    /** El lote se encuentra en revision de calidad. */
    EN_CONTROL,

    /** El lote aprobo el control y cuenta con certificado gourmet. */
    CERTIFICADO,

    /** El lote no cumple los estandares de calidad. */
    RECHAZADO,

    /** El lote fue entregado a un distribuidor. */
    DESPACHADO;
}
