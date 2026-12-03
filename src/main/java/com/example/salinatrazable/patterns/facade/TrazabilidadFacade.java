package com.example.salinatrazable.patterns.facade;

import com.example.salinatrazable.domain.FrascoSalArtesanal;
import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.dto.CertificadoRequest;
import com.example.salinatrazable.dto.ControlCalidadRequest;
import com.example.salinatrazable.dto.CrearLoteRequest;
import com.example.salinatrazable.dto.GenerarSelloRequest;
import com.example.salinatrazable.dto.LoteCompletoResponse;
import com.example.salinatrazable.dto.LoteResponse;
import com.example.salinatrazable.dto.SelloResponse;
import com.example.salinatrazable.dto.SolicitudLoteCompleto;
import com.example.salinatrazable.exception.RecursoNoEncontradoException;
import com.example.salinatrazable.patterns.singleton.GeneradorCodigos;
import com.example.salinatrazable.repository.LoteSalArtesanalRepository;
import com.example.salinatrazable.repository.ProductoSalRepository;
import com.example.salinatrazable.service.LoteService;
import com.example.salinatrazable.service.SelloService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * Fachada del proceso de trazabilidad (patrón <b>Facade</b>).
 *
 * <p><b>Problema:</b> registrar un producto listo para la venta exige cinco operaciones
 * encadenadas (lote, control de calidad, certificado, envasado y sello). Si el cliente de la
 * API tuviera que ejecutarlas una por una, necesitaría conocer el orden correcto y los
 * identificadores intermedios, y cualquier error de secuencia rompería la trazabilidad.</p>
 *
 * <p><b>Solución:</b> esta fachada expone una única operación de alto nivel y coordina los
 * subsistemas por dentro. El cliente solo envía los datos del proceso y recibe el resultado
 * final: código de lote, producto, sello y URL de verificación.</p>
 */
@Service
public class TrazabilidadFacade {

    /** Servicio de lotes. */
    private final LoteService loteService;

    /** Servicio de sellos. */
    private final SelloService selloService;

    /** Repositorio de lotes, usado para asociar el producto envasado. */
    private final LoteSalArtesanalRepository loteRepository;

    /** Repositorio de productos. */
    private final ProductoSalRepository productoRepository;

    /**
     * Crea la fachada con sus subsistemas.
     *
     * @param loteService servicio de lotes
     * @param selloService servicio de sellos
     * @param loteRepository repositorio de lotes
     * @param productoRepository repositorio de productos
     */
    public TrazabilidadFacade(final LoteService loteService, final SelloService selloService,
                              final LoteSalArtesanalRepository loteRepository,
                              final ProductoSalRepository productoRepository) {
        this.loteService = loteService;
        this.selloService = selloService;
        this.loteRepository = loteRepository;
        this.productoRepository = productoRepository;
    }

    /**
     * Ejecuta el proceso completo: registro, control, certificación, envasado y sello.
     *
     * @param solicitud datos del proceso
     * @return resumen con el lote, el producto y el sello generado
     */
    @Transactional
    public LoteCompletoResponse registrarLoteCertificado(final SolicitudLoteCompleto solicitud) {
        LoteResponse lote = loteService.crear(new CrearLoteRequest(solicitud.pozaId(),
                solicitud.fechaProduccion(), solicitud.cantidadKg(), solicitud.tipoSal(),
                "Lote creado mediante el proceso completo de trazabilidad"));
        loteService.registrarControl(lote.id(), new ControlCalidadRequest(LocalDate.now(),
                solicitud.humedadPorcentaje(), solicitud.impurezasPorcentaje(), solicitud.nivel(),
                "Control ejecutado por la fachada de trazabilidad"));
        LoteResponse certificado = loteService.certificar(lote.id(), new CertificadoRequest(
                solicitud.entidadCertificadora(), solicitud.fechaVencimiento(), solicitud.puntaje()));

        LoteSalArtesanal entidad = loteRepository.findById(lote.id())
                .orElseThrow(() -> new RecursoNoEncontradoException("lote", lote.id()));
        FrascoSalArtesanal frasco = new FrascoSalArtesanal(
                GeneradorCodigos.getInstancia().generarCodigoProducto(certificado.codigoLote()),
                solicitud.pesoGramos(), LocalDate.now(), "VIDRIO");
        frasco.setLote(entidad);
        productoRepository.save(frasco);

        SelloResponse sello = selloService.generar(new GenerarSelloRequest(frasco.getId(),
                TipoSello.GOURMET));
        return new LoteCompletoResponse(certificado.codigoLote(), certificado.estado(),
                frasco.getCodigoProducto(), sello.codigoSello(), sello.token(),
                sello.urlVerificacion());
    }
}
