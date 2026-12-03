package com.example.salinatrazable.patterns.decorator;

import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.domain.enums.ResultadoVerificacion;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;

/**
 * Decorador que alerta sobre el posible reuso de un sello.
 *
 * <p>Un sello legitimo se escanea pocas veces. Si un mismo token supera el umbral de
 * escaneos, es probable que el QR haya sido copiado en varios envases; el resultado pasa a
 * {@link ResultadoVerificacion#SOSPECHOSO} y se avisa al consumidor.</p>
 */
public class VerificacionConAlertaReuso extends VerificacionDecorator {

    /** Cantidad de escaneos a partir de la cual se considera sospechoso. */
    private static final int UMBRAL_ESCANEOS = 25;

    /**
     * Crea el decorador.
     *
     * @param delegado servicio de verificacion envuelto
     */
    public VerificacionConAlertaReuso(final ServicioVerificacion delegado) {
        super(delegado);
    }

    @Override
    protected ResultadoVerificacionDTO decorar(final ResultadoVerificacionDTO resultado, final String token,
                                               final CanalVerificacion canal) {
        if (resultado.getResultado() != ResultadoVerificacion.AUTENTICO) {
            return resultado;
        }
        if (resultado.getEscaneos() > UMBRAL_ESCANEOS) {
            resultado.setResultado(ResultadoVerificacion.SOSPECHOSO);
            resultado.setMensaje("El sello fue escaneado " + resultado.getEscaneos()
                    + " veces; podría tratarse de una copia del código QR.");
            resultado.agregarValidacion("REUSO_DETECTADO");
            return resultado;
        }
        resultado.agregarValidacion("SIN_INDICIOS_REUSO");
        return resultado;
    }
}
