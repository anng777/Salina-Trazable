package com.example.salinatrazable.service.impl;

import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;
import com.example.salinatrazable.patterns.decorator.ServicioVerificacion;
import com.example.salinatrazable.service.VerificacionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementacion del servicio de verificacion publica.
 *
 * <p>No contiene logica propia: delega en la cadena de decoradores configurada en
 * {@code PatronesConfig}. La transaccion se declara aqui para que la carga perezosa de las
 * relaciones del lote funcione dentro del mismo contexto de persistencia.</p>
 */
@Service
public class VerificacionServiceImpl implements VerificacionService {

    /** Cadena de verificacion decorada. */
    private final ServicioVerificacion servicioVerificacion;

    /**
     * Crea el servicio.
     *
     * @param servicioVerificacion cadena de verificacion decorada
     */
    public VerificacionServiceImpl(final ServicioVerificacion servicioVerificacion) {
        this.servicioVerificacion = servicioVerificacion;
    }

    @Override
    @Transactional
    public ResultadoVerificacionDTO verificar(final String token, final CanalVerificacion canal,
                                              final String direccionIp) {
        return servicioVerificacion.verificar(token, canal, direccionIp);
    }
}
