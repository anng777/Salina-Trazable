package com.example.salinatrazable.patterns.factory;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.TipoProducto;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.exception.ReglaNegocioException;
import com.example.salinatrazable.patterns.singleton.GeneradorCodigos;

/**
 * Base comun de los creadores concretos de sellos.
 *
 * <p>Concentra la parte del algoritmo de creacion que no varia entre tipos de sello:
 * obtener los codigos del Singleton, armar la URL de verificacion y asociar el sello al
 * producto. Cada subclase solo decide que presentacion acepta.</p>
 */
public abstract class CreadorSelloBase implements CreadorSello {

    /**
     * Construye el sello usando los codigos del Singleton.
     *
     * @param producto producto al que se adhiere el sello
     * @param urlBase URL base del servicio de verificacion
     * @param tipo tipo de sello a crear
     * @param prefijo prefijo del codigo legible
     * @return sello generado y asociado al producto
     */
    protected SelloSeguridadQR construir(final ProductoSal producto, final String urlBase,
                                         final TipoSello tipo, final String prefijo) {
        GeneradorCodigos generador = GeneradorCodigos.getInstancia();
        String codigo = generador.generarCodigoSello(prefijo);
        String token = generador.generarToken();
        SelloSeguridadQR sello = new SelloSeguridadQR(codigo, token,
                generador.generarUrlVerificacion(urlBase, token), tipo);
        sello.setProducto(producto);
        producto.setSello(sello);
        return sello;
    }

    /**
     * Valida que el producto sea de la presentacion esperada.
     *
     * @param producto producto a validar
     * @param esperado tipo de producto esperado
     */
    protected void validarPresentacion(final ProductoSal producto, final TipoProducto esperado) {
        if (producto.getTipoProducto() != esperado) {
            throw new ReglaNegocioException(String.format(
                    "El sello %s solo aplica a productos de tipo %s y el producto es %s",
                    getClass().getSimpleName(), esperado, producto.getTipoProducto()));
        }
    }
}
