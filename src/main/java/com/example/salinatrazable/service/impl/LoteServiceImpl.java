package com.example.salinatrazable.service.impl;

import com.example.salinatrazable.domain.CertificadoGourmet;
import com.example.salinatrazable.domain.ControlCalidad;
import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.PozaExtraccion;
import com.example.salinatrazable.domain.enums.EstadoLote;
import com.example.salinatrazable.domain.enums.NivelCalidad;
import com.example.salinatrazable.domain.enums.TipoEvento;
import com.example.salinatrazable.dto.CertificadoRequest;
import com.example.salinatrazable.dto.ControlCalidadRequest;
import com.example.salinatrazable.dto.CrearLoteRequest;
import com.example.salinatrazable.dto.LoteResponse;
import com.example.salinatrazable.exception.RecursoNoEncontradoException;
import com.example.salinatrazable.exception.ReglaNegocioException;
import com.example.salinatrazable.mapper.LoteMapper;
import com.example.salinatrazable.patterns.observer.EventoLote;
import com.example.salinatrazable.patterns.observer.PublicadorEventosLote;
import com.example.salinatrazable.patterns.singleton.GeneradorCodigos;
import com.example.salinatrazable.repository.CertificadoGourmetRepository;
import com.example.salinatrazable.repository.ControlCalidadRepository;
import com.example.salinatrazable.repository.LoteSalArtesanalRepository;
import com.example.salinatrazable.repository.PozaExtraccionRepository;
import com.example.salinatrazable.service.LoteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Implementacion del servicio de lotes.
 *
 * <p>Aplica las reglas del ciclo de vida: solo se registra sal de pozas activas, un lote
 * rechazado no puede certificarse y la certificacion exige un control de calidad previo.
 * Los codigos se obtienen del Singleton {@link GeneradorCodigos}.</p>
 */
@Service
public class LoteServiceImpl implements LoteService {

    /** Repositorio de lotes. */
    private final LoteSalArtesanalRepository loteRepository;

    /** Repositorio de pozas. */
    private final PozaExtraccionRepository pozaRepository;

    /** Repositorio de controles de calidad. */
    private final ControlCalidadRepository controlCalidadRepository;

    /** Repositorio de certificados. */
    private final CertificadoGourmetRepository certificadoRepository;

    /** Sujeto observable que publica los eventos del lote. */
    private final PublicadorEventosLote publicadorEventos;

    /**
     * Crea el servicio con sus dependencias.
     *
     * @param loteRepository repositorio de lotes
     * @param pozaRepository repositorio de pozas
     * @param controlCalidadRepository repositorio de controles
     * @param certificadoRepository repositorio de certificados
     * @param publicadorEventos publicador de eventos del lote
     */
    public LoteServiceImpl(final LoteSalArtesanalRepository loteRepository,
                           final PozaExtraccionRepository pozaRepository,
                           final ControlCalidadRepository controlCalidadRepository,
                           final CertificadoGourmetRepository certificadoRepository,
                           final PublicadorEventosLote publicadorEventos) {
        this.loteRepository = loteRepository;
        this.pozaRepository = pozaRepository;
        this.controlCalidadRepository = controlCalidadRepository;
        this.certificadoRepository = certificadoRepository;
        this.publicadorEventos = publicadorEventos;
    }

    @Override
    @Transactional
    public LoteResponse crear(final CrearLoteRequest request) {
        PozaExtraccion poza = pozaRepository.findById(request.pozaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("poza", request.pozaId()));
        if (!poza.estaDisponible()) {
            throw new ReglaNegocioException("La poza " + poza.getCodigo()
                    + " no está disponible para extracción (estado " + poza.getEstado() + ")");
        }
        String codigo = GeneradorCodigos.getInstancia().generarCodigoLote(nombreComunidad(poza));
        if (loteRepository.existsByCodigoLote(codigo)) {
            throw new ReglaNegocioException("El codigo de lote " + codigo + " ya existe");
        }
        LoteSalArtesanal lote = new LoteSalArtesanal(codigo, request.fechaProduccion(),
                request.cantidadKg(), request.tipoSal());
        lote.setPoza(poza);
        lote.setObservaciones(request.observaciones());
        poza.registrarExtraccion(request.fechaProduccion());
        LoteSalArtesanal guardado = loteRepository.save(lote);
        publicadorEventos.publicar(EventoLote.de(TipoEvento.REGISTRO_LOTE, codigo, guardado.getId(),
                "Lote " + codigo + " registrado en la poza " + poza.getCodigo()));
        return LoteMapper.toResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoteResponse> listar() {
        return loteRepository.findAllByOrderByFechaProduccionDesc().stream()
                .map(LoteMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LoteResponse obtener(final Long id) {
        return LoteMapper.toResponse(buscar(id));
    }

    @Override
    @Transactional
    public LoteResponse registrarControl(final Long id, final ControlCalidadRequest request) {
        LoteSalArtesanal lote = buscar(id);
        if (lote.getEstado() == EstadoLote.DESPACHADO) {
            throw new ReglaNegocioException("El lote " + lote.getCodigoLote() + " ya fue despachado");
        }
        ControlCalidad control = new ControlCalidad(request.fechaControl(),
                request.humedadPorcentaje(), request.impurezasPorcentaje(), request.nivel());
        control.setObservacion(request.observacion());
        control.setLote(lote);
        controlCalidadRepository.save(control);
        lote.marcarEnControl();
        if (request.nivel() == NivelCalidad.C) {
            lote.setEstado(EstadoLote.RECHAZADO);
        }
        publicadorEventos.publicar(EventoLote.de(TipoEvento.CONTROL_CALIDAD, lote.getCodigoLote(),
                lote.getId(), "Control de calidad nivel " + request.nivel()
                        + " para el lote " + lote.getCodigoLote()));
        return LoteMapper.toResponse(lote);
    }

    @Override
    @Transactional
    public LoteResponse certificar(final Long id, final CertificadoRequest request) {
        LoteSalArtesanal lote = buscar(id);
        if (lote.getEstado() != EstadoLote.EN_CONTROL) {
            throw new ReglaNegocioException("Solo se certifican lotes con control de calidad aprobado; el lote "
                    + lote.getCodigoLote() + " esta en estado " + lote.getEstado());
        }
        if (lote.getCertificado() != null || certificadoRepository.findByLoteId(id).isPresent()) {
            throw new ReglaNegocioException("El lote " + lote.getCodigoLote() + " ya tiene un certificado gourmet");
        }
        String numero = GeneradorCodigos.getInstancia().generarNumeroCertificado();
        CertificadoGourmet certificado = new CertificadoGourmet(numero, request.entidadCertificadora(),
                LocalDate.now(), request.fechaVencimiento(), request.puntaje());
        certificado.setLote(lote);
        lote.setCertificado(certificado);
        lote.certificar();
        LoteSalArtesanal guardado = loteRepository.save(lote);
        publicadorEventos.publicar(EventoLote.de(TipoEvento.CERTIFICACION, lote.getCodigoLote(),
                guardado.getId(), "Lote " + lote.getCodigoLote()
                        + " certificado con el numero " + numero));
        return LoteMapper.toResponse(guardado);
    }

    /**
     * Busca un lote o lanza una excepcion de recurso no encontrado.
     *
     * @param id identificador del lote
     * @return lote encontrado
     */
    private LoteSalArtesanal buscar(final Long id) {
        return loteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("lote", id));
    }

    /**
     * Obtiene el nombre de la comunidad de la poza para usarlo como prefijo del codigo.
     *
     * @param poza poza de origen
     * @return nombre de la comunidad o UNICA si no esta disponible
     */
    private String nombreComunidad(final PozaExtraccion poza) {
        if (poza.getFamilia() == null || poza.getFamilia().getComunidad() == null) {
            return "UNICA";
        }
        return poza.getFamilia().getComunidad().getNombre();
    }
}
