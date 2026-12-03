package com.example.salinatrazable.domain.enums;

/**
 * Vigencia del certificado gourmet de un lote.
 */
public enum EstadoCertificado {

    /** El certificado se encuentra vigente. */
    VIGENTE,

    /** El certificado supero su fecha de vencimiento. */
    VENCIDO,

    /** El certificado fue revocado por la entidad certificadora. */
    REVOCADO;
}
