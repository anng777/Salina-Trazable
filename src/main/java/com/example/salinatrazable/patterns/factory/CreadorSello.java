package com.example.salinatrazable.patterns.factory;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.TipoSello;

/**
 * Fabrica abstracta de sellos QR (patron <b>Factory Method</b>).
 *
 * <p><b>Problema:</b> cada presentacion de sal necesita un sello distinto: el frasco
 * gourmet lleva un sello reforzado con validacion de certificado, el frasco estandar un
 * sello simple y el saco a granel un sello de trazabilidad masiva. Si el servicio de
 * sellos instanciara cada variante con <code>if/else</code>, cada nuevo tipo de sello
 * obligaria a modificar ese servicio.</p>
 *
 * <p><b>Solucion:</b> se define este contrato de creacion. Cada implementacion decide si
 * soporta un tipo de sello y como construirlo. El servicio solo pide "crea un sello de
 * este tipo" a la fabrica, sin conocer las clases concretas (principio abierto/cerrado).</p>
 */
public interface CreadorSello {

    /**
     * Indica si el creador puede fabricar el tipo de sello solicitado.
     *
     * @param tipo tipo de sello solicitado
     * @return {@code true} si el creador soporta ese tipo
     */
    boolean soporta(TipoSello tipo);

    /**
     * Crea y configura un sello de seguridad para el producto indicado.
     *
     * @param producto producto al que se adhiere el sello
     * @param urlBase URL base para construir la URL de verificacion
     * @return sello generado y asociado al producto
     */
    SelloSeguridadQR crear(ProductoSal producto, String urlBase);

    /**
     * Descripcion legible del creador, usada en la documentacion y en el endpoint de patrones.
     *
     * @return descripcion del creador
     */
    String getDescripcion();
}
