package com.example.salinatrazable.config;

import com.example.salinatrazable.patterns.decorator.ServicioVerificacion;
import com.example.salinatrazable.patterns.decorator.VerificacionAuditada;
import com.example.salinatrazable.patterns.decorator.VerificacionBase;
import com.example.salinatrazable.patterns.decorator.VerificacionConAlertaReuso;
import com.example.salinatrazable.patterns.decorator.VerificacionConCertificado;
import com.example.salinatrazable.repository.CertificadoGourmetRepository;
import com.example.salinatrazable.repository.SelloSeguridadQRRepository;
import com.example.salinatrazable.repository.VerificacionConsumidorRepository;
import com.example.salinatrazable.service.AuditoriaService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuracion de la cadena del patron Decorator.
 *
 * <p>El orden importa: primero se resuelve el token, luego se valida el certificado, despues
 * se detecta el reuso y finalmente se audita el resultado definitivo. Cambiar el orden o
 * quitar un decorador es tan simple como editar este metodo, sin tocar la logica de negocio.</p>
 */
@Configuration
public class PatronesConfig {

    /**
     * Arma la cadena de verificacion de sellos QR.
     *
     * @param selloRepository repositorio de sellos
     * @param verificacionRepository repositorio de verificaciones
     * @param certificadoRepository repositorio de certificados
     * @param auditoriaService servicio de auditoria
     * @return servicio de verificacion con los tres decoradores aplicados
     */
    @Bean
    public ServicioVerificacion servicioVerificacion(final SelloSeguridadQRRepository selloRepository,
                                                     final VerificacionConsumidorRepository verificacionRepository,
                                                     final CertificadoGourmetRepository certificadoRepository,
                                                     final AuditoriaService auditoriaService) {
        ServicioVerificacion base = new VerificacionBase(selloRepository, verificacionRepository);
        ServicioVerificacion conCertificado = new VerificacionConCertificado(base, certificadoRepository);
        ServicioVerificacion conAlerta = new VerificacionConAlertaReuso(conCertificado);
        return new VerificacionAuditada(conAlerta, auditoriaService);
    }
}
