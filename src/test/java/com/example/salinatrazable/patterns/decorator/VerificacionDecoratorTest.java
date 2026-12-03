package com.example.salinatrazable.patterns.decorator;

import com.example.salinatrazable.domain.CertificadoGourmet;
import com.example.salinatrazable.domain.ComunidadSalinera;
import com.example.salinatrazable.domain.FamiliaSalinera;
import com.example.salinatrazable.domain.FrascoSalArtesanal;
import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.PozaExtraccion;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.domain.enums.ResultadoVerificacion;
import com.example.salinatrazable.domain.enums.TipoSal;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;
import com.example.salinatrazable.repository.CertificadoGourmetRepository;
import com.example.salinatrazable.repository.SelloSeguridadQRRepository;
import com.example.salinatrazable.repository.VerificacionConsumidorRepository;
import com.example.salinatrazable.service.AuditoriaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Pruebas del patron Decorator sobre la cadena de verificacion de sellos.
 */
class VerificacionDecoratorTest {

    /** Token valido usado en las pruebas. */
    private static final String TOKEN_VALIDO = "A1B2C3D4E5F60718293A4B5C6D7E8F90";

    /** Token inexistente usado en las pruebas. */
    private static final String TOKEN_INVALIDO = "TOKEN-QUE-NO-EXISTE";

    /** Repositorio de sellos simulado. */
    private SelloSeguridadQRRepository selloRepository;

    /** Servicio de auditoria simulado. */
    private AuditoriaService auditoriaService;

    /** Cadena completa de verificacion. */
    private ServicioVerificacion cadena;

    /** Sello de prueba. */
    private SelloSeguridadQR sello;

    @BeforeEach
    void setUp() {
        selloRepository = mock(SelloSeguridadQRRepository.class);
        VerificacionConsumidorRepository verificacionRepository = mock(VerificacionConsumidorRepository.class);
        CertificadoGourmetRepository certificadoRepository = mock(CertificadoGourmetRepository.class);
        auditoriaService = mock(AuditoriaService.class);

        sello = construirSelloConLoteCertificado();
        when(selloRepository.findByToken(TOKEN_VALIDO)).thenReturn(Optional.of(sello));
        when(selloRepository.findByToken(TOKEN_INVALIDO)).thenReturn(Optional.empty());

        CertificadoGourmet certificado = new CertificadoGourmet("CERT-2026-0001", "INDECOPI",
                LocalDate.now(), LocalDate.now().plusMonths(6), 94.0);
        certificado.setLote(sello.getProducto().getLote());
        when(certificadoRepository.findByLoteId(anyLong())).thenReturn(Optional.of(certificado));

        ServicioVerificacion base = new VerificacionBase(selloRepository, verificacionRepository);
        ServicioVerificacion conCertificado = new VerificacionConCertificado(base, certificadoRepository);
        ServicioVerificacion conAlerta = new VerificacionConAlertaReuso(conCertificado);
        cadena = new VerificacionAuditada(conAlerta, auditoriaService);
    }

    /**
     * Construye un sello asociado a un lote, poza, familia y comunidad.
     *
     * @return sello listo para verificar
     */
    private SelloSeguridadQR construirSelloConLoteCertificado() {
        ComunidadSalinera comunidad = new ComunidadSalinera("Maras", "Maras", "Urubamba", "Cusco", 3380);
        FamiliaSalinera familia = new FamiliaSalinera("FAM-001", "Rosa", "Quispe");
        comunidad.agregarFamilia(familia);
        PozaExtraccion poza = new PozaExtraccion("POZ-001", "Qoripata", 1200.0);
        familia.agregarPoza(poza);
        LoteSalArtesanal lote = new LoteSalArtesanal("LOT-MARAS-2026-0001", LocalDate.now().minusDays(5),
                new BigDecimal("100.00"), TipoSal.FLOR_DE_SAL);
        lote.setId(7L);
        lote.setPoza(poza);
        FrascoSalArtesanal frasco = new FrascoSalArtesanal("PRD-001", 250, LocalDate.now(), "VIDRIO");
        frasco.setLote(lote);
        SelloSeguridadQR nuevoSello = new SelloSeguridadQR("SEL-GOU-2026-00001", TOKEN_VALIDO,
                "http://localhost:8080/verificar/" + TOKEN_VALIDO, TipoSello.GOURMET);
        nuevoSello.setProducto(frasco);
        nuevoSello.activar();
        return nuevoSello;
    }

    @Test
    @DisplayName("Un sello activo se reporta autentico y con certificado vigente")
    void selloActivoConCertificado() {
        ResultadoVerificacionDTO resultado = cadena.verificar(TOKEN_VALIDO, CanalVerificacion.WEB_MOVIL,
                "190.120.10.5");

        assertThat(resultado.getResultado()).isEqualTo(ResultadoVerificacion.AUTENTICO);
        assertThat(resultado.isCertificadoVigente()).isTrue();
        assertThat(resultado.getNumeroCertificado()).isEqualTo("CERT-2026-0001");
        assertThat(resultado.getValidaciones()).contains("SELLO_ACTIVO", "CERTIFICADO_VIGENTE",
                "SIN_INDICIOS_REUSO", "AUDITORIA_REGISTRADA");
        assertThat(resultado.getComunidad()).isEqualTo("Maras");
        verify(auditoriaService).registrar(any(), any(), any(), any());
    }

    @Test
    @DisplayName("Un sello escaneado muchas veces pasa a sospechoso")
    void selloReutilizadoEsSospechoso() {
        for (int i = 0; i < 30; i++) {
            sello.registrarEscaneo();
        }

        ResultadoVerificacionDTO resultado = cadena.verificar(TOKEN_VALIDO,
                CanalVerificacion.WEB_ESCRITORIO, null);

        assertThat(resultado.getResultado()).isEqualTo(ResultadoVerificacion.SOSPECHOSO);
        assertThat(resultado.getValidaciones()).contains("REUSO_DETECTADO");
        assertThat(resultado.getMensaje()).contains("veces");
    }

    @Test
    @DisplayName("Un token desconocido no se encuentra pero igual se audita")
    void tokenDesconocido() {
        ResultadoVerificacionDTO resultado = cadena.verificar(TOKEN_INVALIDO, CanalVerificacion.API, null);

        assertThat(resultado.getResultado()).isEqualTo(ResultadoVerificacion.NO_ENCONTRADO);
        assertThat(resultado.getValidaciones()).contains("TOKEN_NO_REGISTRADO", "AUDITORIA_REGISTRADA");
        verify(auditoriaService).registrar(any(), any(), any(), any());
    }
}
