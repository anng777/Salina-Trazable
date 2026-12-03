package com.example.salinatrazable.service;

/**
 * Servicio de generacion de la imagen del codigo QR.
 *
 * <p>El sistema ya guardaba el token y la URL de verificacion; este servicio convierte esa URL
 * en una imagen PNG lista para imprimir en la etiqueta del producto.</p>
 */
public interface QrService {

    /**
     * Genera la imagen PNG de un codigo QR.
     *
     * @param contenido texto a codificar (normalmente la URL de verificacion)
     * @param lado tamano de la imagen en pixeles (ancho y alto)
     * @return bytes de la imagen PNG
     */
    byte[] generarPng(String contenido, int lado);
}
