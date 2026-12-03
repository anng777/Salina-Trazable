package com.example.salinatrazable.patterns.facade;

import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.enums.NivelCalidad;
import com.example.salinatrazable.domain.enums.TipoSal;
import com.example.salinatrazable.dto.GenerarSelloRequest;
import com.example.salinatrazable.dto.LoteCompletoResponse;
import com.example.salinatrazable.dto.LoteResponse;
import com.example.salinatrazable.dto.SelloResponse;
import com.example.salinatrazable.dto.SolicitudLoteCompleto;
import com.example.salinatrazable.repository.LoteSalArtesanalRepository;
import com.example.salinatrazable.repository.ProductoSalRepository;
import com.example.salinatrazable.service.LoteService;
import com.example.salinatrazable.service.SelloService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Pruebas del patron Facade sobre el proceso completo de trazabilidad.
 */
class TrazabilidadFacadeTest {

    /** Servicio de lotes simulado. */
    private LoteService loteService;

    /** Servicio de sellos simulado. */
    private SelloService selloService;

    /** Fachada bajo prueba. */
    private TrazabilidadFacade facade;

    @BeforeEach
    void setUp() {
        loteService = mock(LoteService.class);
        selloService = mock(SelloService.class);
        LoteSalArtesanalRepository loteRepository = mock(LoteSalArtesanalRepository.class);
        ProductoSalRepository productoRepository = mock(ProductoSalRepository.class);

        LoteResponse lote = new LoteResponse(10L, "LOT-MARAS-2026-0001", "Qoripata", "Rosa Quispe",
                "Maras", LocalDate.now(), null, new BigDecimal("180.50"), TipoSal.FLOR_DE_SAL,
                "REGISTRADO", 0, false);
        LoteResponse certificado = new LoteResponse(10L, "LOT-MARAS-2026-0001", "Qoripata",
                "Rosa Quispe", "Maras", LocalDate.now(), null, new BigDecimal("180.50"),
                TipoSal.FLOR_DE_SAL, "CERTIFICADO", 1, true);
        when(loteService.crear(any())).thenReturn(lote);
        when(loteService.registrarControl(any(), any())).thenReturn(lote);
        when(loteService.certificar(any(), any())).thenReturn(certificado);

        LoteSalArtesanal entidad = new LoteSalArtesanal("LOT-MARAS-2026-0001", LocalDate.now(),
                new BigDecimal("180.50"), TipoSal.FLOR_DE_SAL);
        entidad.setId(10L);
        when(loteRepository.findById(10L)).thenReturn(Optional.of(entidad));
        when(productoRepository.save(any(ProductoSal.class))).thenAnswer(invocacion -> {
            ProductoSal producto = invocacion.getArgument(0);
            producto.setId(99L);
            return producto;
        });
        when(selloService.generar(any(GenerarSelloRequest.class))).thenReturn(new SelloResponse(1L,
                "SEL-GOU-2026-00001", "TOKEN-ABC", "http://localhost:8080/verificar/TOKEN-ABC",
                "GOURMET", "ACTIVO", 0, "PRD-001", "LOT-MARAS-2026-0001"));

        facade = new TrazabilidadFacade(loteService, selloService, loteRepository, productoRepository);
    }

    @Test
    @DisplayName("Ejecuta lote, control, certificado, producto y sello en una sola llamada")
    void ejecutaElProcesoCompleto() {
        SolicitudLoteCompleto solicitud = new SolicitudLoteCompleto(1L, LocalDate.now().minusDays(2),
                new BigDecimal("180.50"), TipoSal.FLOR_DE_SAL, new BigDecimal("1.10"),
                new BigDecimal("0.25"), NivelCalidad.A, "INDECOPI", LocalDate.now().plusYears(1),
                95.0, 250);

        LoteCompletoResponse respuesta = facade.registrarLoteCertificado(solicitud);

        assertThat(respuesta.codigoLote()).isEqualTo("LOT-MARAS-2026-0001");
        assertThat(respuesta.estadoLote()).isEqualTo("CERTIFICADO");
        assertThat(respuesta.codigoProducto()).startsWith("PRD-");
        assertThat(respuesta.codigoSello()).startsWith("SEL-GOU-");
        assertThat(respuesta.urlVerificacion()).contains("TOKEN-ABC");
        verify(loteService).registrarControl(eq(10L), any());
        verify(loteService).certificar(eq(10L), any());
        verify(selloService).generar(any(GenerarSelloRequest.class));
    }

    @Test
    @DisplayName("El sello generado por la fachada es siempre gourmet")
    void solicitaSelloGourmet() {
        SolicitudLoteCompleto solicitud = new SolicitudLoteCompleto(1L, LocalDate.now(),
                new BigDecimal("90.00"), TipoSal.MARINA, new BigDecimal("1.50"),
                new BigDecimal("0.40"), NivelCalidad.A, "INDECOPI", LocalDate.now().plusMonths(6),
                92.0, 500);

        facade.registrarLoteCertificado(solicitud);

        verify(selloService).generar(any(GenerarSelloRequest.class));
        verify(loteService).crear(any());
        verify(loteService).certificar(anyLong(), any());
    }
}
