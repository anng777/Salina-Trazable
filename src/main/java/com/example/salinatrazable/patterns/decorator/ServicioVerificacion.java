package com.example.salinatrazable.patterns.decorator;

import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;

/**
 * Contrato del servicio de verificacion de sellos QR (patron <b>Decorator</b>).
 *
 * <p><b>Problema:</b> la verificacion de un sello debe resolver varias necesidades que
 * cambian con el tiempo: confirmar el token, avisar si el lote tiene certificado gourmet,
 * alertar cuando un sello se escanea demasiadas veces (posible copia) y dejar registro de
 * auditoria. Resolverlo todo en un solo metodo produce una clase rigida y dificil de probar.</p>
 *
 * <p><b>Solucion:</b> este contrato define la operacion base y los decoradores la envuelven
 * para agregar comportamiento sin modificar la clase original. La cadena se arma en
 * {@code PatronesConfig}, de modo que se puede cambiar el orden o quitar un decorador sin
 * tocar la logica base.</p>
 */
public interface ServicioVerificacion {

    /**
     * Verifica un token de sello QR.
     *
     * @param token token contenido en el QR
     * @param canal canal desde el que se realiza la consulta
     * @param direccionIp direccion IP del consumidor (puede ser nula)
     * @return resultado enriquecido por los decoradores aplicados
     */
    ResultadoVerificacionDTO verificar(String token, CanalVerificacion canal, String direccionIp);
}
