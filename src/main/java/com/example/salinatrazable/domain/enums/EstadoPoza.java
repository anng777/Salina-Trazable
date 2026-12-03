package com.example.salinatrazable.domain.enums;

/**
 * Situacion operativa de una poza de extraccion.
 */
public enum EstadoPoza {

    /** La poza se encuentra en produccion. */
    ACTIVA,

    /** La poza esta en descanso para recuperar la costra de sal. */
    EN_DESCANSO,

    /** La poza no tiene capacidad de extraccion. */
    AGOTADA;
}
