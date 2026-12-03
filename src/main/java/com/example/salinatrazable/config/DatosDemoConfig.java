package com.example.salinatrazable.config;

import com.example.salinatrazable.domain.ComunidadSalinera;
import com.example.salinatrazable.domain.FamiliaSalinera;
import com.example.salinatrazable.domain.FrascoSalArtesanal;
import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.PozaExtraccion;
import com.example.salinatrazable.domain.SacoSalArtesanal;
import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.domain.enums.NivelCalidad;
import com.example.salinatrazable.domain.enums.TipoCliente;
import com.example.salinatrazable.domain.enums.TipoSal;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.dto.CertificadoRequest;
import com.example.salinatrazable.dto.ControlCalidadRequest;
import com.example.salinatrazable.dto.CotizarPedidoRequest;
import com.example.salinatrazable.dto.CrearLoteRequest;
import com.example.salinatrazable.dto.CrearPedidoRequest;
import com.example.salinatrazable.dto.GenerarSelloRequest;
import com.example.salinatrazable.dto.ItemPedidoRequest;
import com.example.salinatrazable.dto.LoteResponse;
import com.example.salinatrazable.dto.PedidoResponse;
import com.example.salinatrazable.dto.SelloResponse;
import com.example.salinatrazable.repository.ComunidadSalineraRepository;
import com.example.salinatrazable.repository.LoteSalArtesanalRepository;
import com.example.salinatrazable.repository.ProductoSalRepository;
import com.example.salinatrazable.service.LoteService;
import com.example.salinatrazable.service.PedidoService;
import com.example.salinatrazable.service.SelloService;
import com.example.salinatrazable.service.VerificacionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Carga los datos de demostracion al arrancar la aplicacion.
 *
 * <p>Los datos se crean con los servicios reales, de modo que al abrir Swagger ya existan
 * lotes certificados, sellos activos y un pedido atendido para demostrar los patrones.</p>
 */
@Configuration
public class DatosDemoConfig {

    /** Gramos de un frasco de 250 g. */
    private static final int GRAMOS_FRASCO = 250;

    /** Gramos de un saco de 25 kg. */
    private static final int GRAMOS_SACO = 25000;

    /**
     * Registra comunidades, pozas, lotes, productos, sellos y pedidos de ejemplo.
     *
     * @param comunidadRepository repositorio de comunidades
     * @param loteRepository repositorio de lotes
     * @param productoRepository repositorio de productos
     * @param loteService servicio de lotes
     * @param selloService servicio de sellos
     * @param pedidoService servicio de pedidos
     * @param verificacionService servicio de verificacion
     * @return ejecutor que carga los datos al iniciar
     */
    @Bean
    public CommandLineRunner cargarDatosDemo(final ComunidadSalineraRepository comunidadRepository,
                                             final LoteSalArtesanalRepository loteRepository,
                                             final ProductoSalRepository productoRepository,
                                             final LoteService loteService,
                                             final SelloService selloService,
                                             final PedidoService pedidoService,
                                             final VerificacionService verificacionService) {
        return args -> {
            if (comunidadRepository.count() > 0) {
                return;
            }
            PozaExtraccion pozaPrincipal = sembrarComunidad(comunidadRepository);

            LoteResponse loteCertificado = loteService.crear(new CrearLoteRequest(pozaPrincipal.getId(),
                    LocalDate.now().minusDays(30), new BigDecimal("250.50"), TipoSal.FLOR_DE_SAL,
                    "Primera cosecha de flor de sal de la temporada"));
            loteService.registrarControl(loteCertificado.id(), new ControlCalidadRequest(
                    LocalDate.now().minusDays(28), new BigDecimal("1.20"), new BigDecimal("0.30"),
                    NivelCalidad.A, "Cristalizacion uniforme y sin impurezas visibles"));
            loteService.certificar(loteCertificado.id(), new CertificadoRequest("INDECOPI",
                    LocalDate.now().plusYears(1), 96.5));

            LoteResponse loteMarino = loteService.crear(new CrearLoteRequest(pozaPrincipal.getId(),
                    LocalDate.now().minusDays(12), new BigDecimal("480.00"), TipoSal.MARINA,
                    "Lote de sal marina para envasado estandar"));

            LoteSalArtesanal certificado = loteRepository.findById(loteCertificado.id()).orElseThrow();
            LoteSalArtesanal marino = loteRepository.findById(loteMarino.id()).orElseThrow();

            FrascoSalArtesanal frascoGourmet = new FrascoSalArtesanal("PRD-GOU-0001", GRAMOS_FRASCO,
                    LocalDate.now().minusDays(25), "VIDRIO");
            frascoGourmet.setLote(certificado);
            productoRepository.save(frascoGourmet);

            SacoSalArtesanal sacoGranel = new SacoSalArtesanal("PRD-GRA-0001", GRAMOS_SACO,
                    LocalDate.now().minusDays(24), "POLIPROPILENO", new BigDecimal("25.00"));
            sacoGranel.setLote(certificado);
            productoRepository.save(sacoGranel);

            FrascoSalArtesanal frascoEstandar = new FrascoSalArtesanal("PRD-EST-0001", 500,
                    LocalDate.now().minusDays(10), "VIDRIO");
            frascoEstandar.setLote(marino);
            productoRepository.save(frascoEstandar);

            SelloResponse selloGourmet = selloService.generar(new GenerarSelloRequest(
                    frascoGourmet.getId(), TipoSello.GOURMET));
            selloService.generar(new GenerarSelloRequest(sacoGranel.getId(), TipoSello.GRANEL));

            verificacionService.verificar(selloGourmet.token(), CanalVerificacion.WEB_MOVIL, "190.120.10.5");

            pedidoService.cotizar(new CotizarPedidoRequest(TipoSello.GOURMET, 120, TipoCliente.DISTRIBUIDOR));
            PedidoResponse pedido = pedidoService.crear(new CrearPedidoRequest("Distribuidora Andina SAC",
                    "ventas@andina.pe", TipoCliente.DISTRIBUIDOR, "20601234567",
                    "Pedido de prueba para la sustentacion",
                    List.of(new ItemPedidoRequest(TipoSello.GOURMET, 120),
                            new ItemPedidoRequest(TipoSello.GRANEL, 40))));
            pedidoService.atender(pedido.id());
        };
    }

    /**
     * Crea la comunidad de Maras con dos familias y tres pozas.
     *
     * @param comunidadRepository repositorio de comunidades
     * @return poza principal usada para sembrar los lotes
     */
    private PozaExtraccion sembrarComunidad(final ComunidadSalineraRepository comunidadRepository) {
        ComunidadSalinera maras = new ComunidadSalinera("Maras", "Maras", "Urubamba", "Cusco", 3380);
        FamiliaSalinera quispe = new FamiliaSalinera("FAM-001", "Rosa", "Quispe");
        quispe.setTelefono("984112233");
        FamiliaSalinera ccorimanya = new FamiliaSalinera("FAM-002", "Julian", "Ccorimanya");
        ccorimanya.setTelefono("984445566");
        maras.agregarFamilia(quispe);
        maras.agregarFamilia(ccorimanya);

        PozaExtraccion qoripata = new PozaExtraccion("POZ-001", "Qoripata", 1200.0);
        quispe.agregarPoza(qoripata);
        PozaExtraccion patahuasi = new PozaExtraccion("POZ-002", "Patahuasi", 950.0);
        quispe.agregarPoza(patahuasi);
        PozaExtraccion yanahuara = new PozaExtraccion("POZ-003", "Yanahuara", 780.0);
        ccorimanya.agregarPoza(yanahuara);

        comunidadRepository.save(maras);
        return qoripata;
    }
}
