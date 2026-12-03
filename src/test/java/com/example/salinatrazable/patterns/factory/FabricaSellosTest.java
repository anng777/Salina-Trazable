package com.example.salinatrazable.patterns.factory;

import com.example.salinatrazable.domain.CertificadoGourmet;
import com.example.salinatrazable.domain.FrascoSalArtesanal;
import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.SacoSalArtesanal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.EstadoSello;
import com.example.salinatrazable.domain.enums.TipoSal;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.exception.ReglaNegocioException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Pruebas del patron Factory Method: seleccion del creador y reglas de cada tipo de sello.
 */
class FabricaSellosTest {

    /** Fabrica con los tres creadores reales. */
    private FabricaSellos fabrica;

    /** Lote certificado usado en las pruebas. */
    private LoteSalArtesanal loteCertificado;

    /** Lote sin certificado usado en las pruebas. */
    private LoteSalArtesanal loteSinCertificado;

    @BeforeEach
    void setUp() {
        fabrica = new FabricaSellos(List.of(new CreadorSelloEstandar(), new CreadorSelloGourmet(),
                new CreadorSelloGranel()));
        loteCertificado = new LoteSalArtesanal("LOT-MARAS-2026-0001", LocalDate.now().minusDays(5),
                new BigDecimal("100.00"), TipoSal.FLOR_DE_SAL);
        CertificadoGourmet certificado = new CertificadoGourmet("CERT-2026-0001", "INDECOPI",
                LocalDate.now(), LocalDate.now().plusYears(1), 95.0);
        certificado.setLote(loteCertificado);
        loteCertificado.setCertificado(certificado);
        loteSinCertificado = new LoteSalArtesanal("LOT-MARAS-2026-0002", LocalDate.now().minusDays(3),
                new BigDecimal("80.00"), TipoSal.MARINA);
    }

    @Test
    @DisplayName("La fabrica crea un sello gourmet para un frasco de lote certificado")
    void creaSelloGourmet() {
        FrascoSalArtesanal frasco = new FrascoSalArtesanal("PRD-001", 250, LocalDate.now(), "VIDRIO");
        frasco.setLote(loteCertificado);

        SelloSeguridadQR sello = fabrica.crear(TipoSello.GOURMET, frasco, "http://localhost:8080");

        assertThat(sello.getTipoSello()).isEqualTo(TipoSello.GOURMET);
        assertThat(sello.getCodigoSello()).startsWith("SEL-GOU-");
        assertThat(sello.getEstado()).isEqualTo(EstadoSello.GENERADO);
        assertThat(sello.getUrlVerificacion()).contains(sello.getToken());
        assertThat(frasco.getSello()).isSameAs(sello);
    }

    @Test
    @DisplayName("No se emite sello gourmet si el lote no esta certificado")
    void rechazaSelloGourmetSinCertificado() {
        FrascoSalArtesanal frasco = new FrascoSalArtesanal("PRD-002", 250, LocalDate.now(), "VIDRIO");
        frasco.setLote(loteSinCertificado);

        assertThatThrownBy(() -> fabrica.crear(TipoSello.GOURMET, frasco, "http://localhost:8080"))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("certificado");
    }

    @Test
    @DisplayName("El sello granel solo aplica a sacos")
    void rechazaSelloGranelEnFrasco() {
        FrascoSalArtesanal frasco = new FrascoSalArtesanal("PRD-003", 250, LocalDate.now(), "VIDRIO");
        frasco.setLote(loteSinCertificado);

        assertThatThrownBy(() -> fabrica.crear(TipoSello.GRANEL, frasco, "http://localhost:8080"))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("SACO");
    }

    @Test
    @DisplayName("El sello granel se crea para un saco")
    void creaSelloGranel() {
        SacoSalArtesanal saco = new SacoSalArtesanal("PRD-004", 25000, LocalDate.now(),
                "POLIPROPILENO", new BigDecimal("25.00"));
        saco.setLote(loteSinCertificado);

        SelloSeguridadQR sello = fabrica.crear(TipoSello.GRANEL, saco, "http://localhost:8080");

        assertThat(sello.getTipoSello()).isEqualTo(TipoSello.GRANEL);
        assertThat(sello.getCodigoSello()).startsWith("SEL-GRA-");
    }

    @Test
    @DisplayName("La fabrica describe los creadores registrados")
    void describeLosCreadores() {
        assertThat(fabrica.descripciones()).hasSize(3)
                .anyMatch(descripcion -> descripcion.contains("gourmet"));
    }
}
