package com.example.salinatrazable.patterns.decorator;

import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.domain.enums.TipoEvento;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;
import com.example.salinatrazable.service.AuditoriaService;

/**
 * Decorador que registra en la bitacora cada verificacion realizada.
 *
 * <p>Se coloca al final de la cadena para auditar el resultado definitivo, incluidos los
 * cambios que aplicaron los decoradores anteriores (por ejemplo, una alerta de reuso).</p>
 */
public class VerificacionAuditada extends VerificacionDecorator {

    /** Servicio de auditoria. */
    private final AuditoriaService auditoriaService;

    /**
     * Crea el decorador.
     *
     * @param delegado servicio de verificacion envuelto
     * @param auditoriaService servicio que registra los eventos
     */
    public VerificacionAuditada(final ServicioVerificacion delegado,
                                final AuditoriaService auditoriaService) {
        super(delegado);
        this.auditoriaService = auditoriaService;
    }

    @Override
    protected ResultadoVerificacionDTO decorar(final ResultadoVerificacionDTO resultado, final String token,
                                               final CanalVerificacion canal) {
        String descripcion = String.format("Verificacion por canal %s del sello %s con resultado %s",
                canal, resultado.getCodigoSello() == null ? token : resultado.getCodigoSello(),
                resultado.getResultado());
        auditoriaService.registrar(TipoEvento.VERIFICACION, descripcion, "SelloSeguridadQR",
                resultado.getIdLote());
        resultado.agregarValidacion("AUDITORIA_REGISTRADA");
        return resultado;
    }
}
