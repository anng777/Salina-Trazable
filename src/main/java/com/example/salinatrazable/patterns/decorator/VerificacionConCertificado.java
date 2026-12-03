package com.example.salinatrazable.patterns.decorator;

import com.example.salinatrazable.domain.CertificadoGourmet;
import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;
import com.example.salinatrazable.repository.CertificadoGourmetRepository;

import java.time.LocalDate;
import java.util.Optional;

/**
 * Decorador que agrega la validacion del certificado gourmet del lote.
 *
 * <p>Si el lote tiene certificado, el consumidor ve el numero y si esta vigente. Si no lo
 * tiene, el resultado lo indica explicitamente para evitar ambiguedades.</p>
 */
public class VerificacionConCertificado extends VerificacionDecorator {

    /** Repositorio de certificados gourmet. */
    private final CertificadoGourmetRepository certificadoRepository;

    /**
     * Crea el decorador.
     *
     * @param delegado servicio de verificacion envuelto
     * @param certificadoRepository repositorio de certificados
     */
    public VerificacionConCertificado(final ServicioVerificacion delegado,
                                      final CertificadoGourmetRepository certificadoRepository) {
        super(delegado);
        this.certificadoRepository = certificadoRepository;
    }

    @Override
    protected ResultadoVerificacionDTO decorar(final ResultadoVerificacionDTO resultado, final String token,
                                               final CanalVerificacion canal) {
        if (resultado.getIdLote() == null) {
            return resultado;
        }
        Optional<CertificadoGourmet> certificado = certificadoRepository.findByLoteId(resultado.getIdLote());
        if (certificado.isEmpty()) {
            resultado.agregarValidacion("SIN_CERTIFICADO");
            return resultado;
        }
        CertificadoGourmet datos = certificado.get();
        boolean vigente = datos.estaVigente(LocalDate.now());
        resultado.setCertificadoVigente(vigente);
        resultado.setNumeroCertificado(datos.getNumeroCertificado());
        resultado.agregarValidacion(vigente ? "CERTIFICADO_VIGENTE" : "CERTIFICADO_NO_VIGENTE");
        return resultado;
    }
}
