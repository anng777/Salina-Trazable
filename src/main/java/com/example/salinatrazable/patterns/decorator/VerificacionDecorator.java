package com.example.salinatrazable.patterns.decorator;

import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;

/**
 * Base de los decoradores de verificacion.
 *
 * <p>Envuelve a otro {@link ServicioVerificacion}, delega la operacion y agrega su propio
 * comportamiento sobre el resultado. Este es el mecanismo central del patron Decorator:
 * composicion en lugar de herencia rigida.</p>
 */
public abstract class VerificacionDecorator implements ServicioVerificacion {

    /** Servicio envuelto al que se delega la verificacion. */
    protected final ServicioVerificacion delegado;

    /**
     * Crea el decorador.
     *
     * @param delegado servicio de verificacion envuelto
     */
    protected VerificacionDecorator(final ServicioVerificacion delegado) {
        this.delegado = delegado;
    }

    @Override
    public ResultadoVerificacionDTO verificar(final String token, final CanalVerificacion canal,
                                              final String direccionIp) {
        ResultadoVerificacionDTO resultado = delegado.verificar(token, canal, direccionIp);
        return decorar(resultado, token, canal);
    }

    /**
     * Agrega el comportamiento propio del decorador sobre el resultado recibido.
     *
     * @param resultado resultado devuelto por el servicio envuelto
     * @param token token consultado
     * @param canal canal de la consulta
     * @return resultado enriquecido
     */
    protected abstract ResultadoVerificacionDTO decorar(ResultadoVerificacionDTO resultado,
                                                        String token, CanalVerificacion canal);
}
