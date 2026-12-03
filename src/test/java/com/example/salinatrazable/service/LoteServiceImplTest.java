package com.example.salinatrazable.service;

import com.example.salinatrazable.domain.ComunidadSalinera;
import com.example.salinatrazable.domain.FamiliaSalinera;
import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.PozaExtraccion;
import com.example.salinatrazable.domain.enums.EstadoPoza;
import com.example.salinatrazable.domain.enums.TipoSal;
import com.example.salinatrazable.dto.CertificadoRequest;
import com.example.salinatrazable.dto.CrearLoteRequest;
import com.example.salinatrazable.dto.LoteResponse;
import com.example.salinatrazable.exception.ReglaNegocioException;
import com.example.salinatrazable.patterns.observer.PublicadorEventosLote;
import com.example.salinatrazable.repository.CertificadoGourmetRepository;
import com.example.salinatrazable.repository.ControlCalidadRepository;
import com.example.salinatrazable.repository.LoteSalArtesanalRepository;
import com.example.salinatrazable.repository.PozaExtraccionRepository;
import com.example.salinatrazable.service.impl.LoteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Pruebas de las reglas de negocio del servicio de lotes.
 */
class LoteServiceImplTest {

    /** Repositorio de lotes simulado. */
    private LoteSalArtesanalRepository loteRepository;

    /** Repositorio de pozas simulado. */
    private PozaExtraccionRepository pozaRepository;

    /** Servicio bajo prueba. */
    private LoteServiceImpl loteService;

    /** Poza activa usada en las pruebas. */
    private PozaExtraccion pozaActiva;

    @BeforeEach
    void setUp() {
        loteRepository = mock(LoteSalArtesanalRepository.class);
        pozaRepository = mock(PozaExtraccionRepository.class);
        loteService = new LoteServiceImpl(loteRepository, pozaRepository,
                mock(ControlCalidadRepository.class), mock(CertificadoGourmetRepository.class),
                mock(PublicadorEventosLote.class));

        pozaActiva = new PozaExtraccion("POZ-001", "Qoripata", 1200.0);
        pozaActiva.setId(1L);
        ComunidadSalinera comunidad = new ComunidadSalinera("Maras", "Maras", "Urubamba", "Cusco", 3380);
        FamiliaSalinera familia = new FamiliaSalinera("FAM-001", "Rosa", "Quispe");
        comunidad.agregarFamilia(familia);
        familia.agregarPoza(pozaActiva);
        when(pozaRepository.findById(1L)).thenReturn(Optional.of(pozaActiva));
        when(loteRepository.existsByCodigoLote(anyString())).thenReturn(false);
        when(loteRepository.save(any(LoteSalArtesanal.class)))
                .thenAnswer(invocacion -> invocacion.getArgument(0));
    }

    @Test
    @DisplayName("Registra un lote en una poza activa y genera su codigo")
    void registraLoteEnPozaActiva() {
        CrearLoteRequest request = new CrearLoteRequest(1L, LocalDate.now(), new BigDecimal("150.00"),
                TipoSal.FLOR_DE_SAL, "Cosecha de prueba");

        LoteResponse respuesta = loteService.crear(request);

        assertThat(respuesta.codigoLote()).startsWith("LOT-MARAS-");
        assertThat(respuesta.estado()).isEqualTo("REGISTRADO");
        assertThat(respuesta.poza()).isEqualTo("Qoripata");
        assertThat(respuesta.cantidadKg()).isEqualByComparingTo("150.00");
    }

    @Test
    @DisplayName("No registra lotes en pozas que no estan activas")
    void rechazaPozaNoDisponible() {
        pozaActiva.setEstado(EstadoPoza.EN_DESCANSO);
        CrearLoteRequest request = new CrearLoteRequest(1L, LocalDate.now(), new BigDecimal("80.00"),
                TipoSal.MARINA, null);

        assertThatThrownBy(() -> loteService.crear(request))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("no está disponible");
    }

    @Test
    @DisplayName("No certifica un lote que no tiene control de calidad aprobado")
    void rechazaCertificacionSinControl() {
        LoteSalArtesanal lote = new LoteSalArtesanal("LOT-MARAS-2026-0009", LocalDate.now(),
                new BigDecimal("50.00"), TipoSal.MARINA);
        lote.setId(9L);
        when(loteRepository.findById(9L)).thenReturn(Optional.of(lote));
        CertificadoRequest request = new CertificadoRequest("INDECOPI", LocalDate.now().plusYears(1), 90.0);

        assertThatThrownBy(() -> loteService.certificar(9L, request))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("control de calidad");
    }
}
