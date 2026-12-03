package com.example.salinatrazable.service.impl;

import com.example.salinatrazable.domain.ComunidadSalinera;
import com.example.salinatrazable.domain.enums.EstadoLote;
import com.example.salinatrazable.dto.ComunidadResponse;
import com.example.salinatrazable.dto.PatronResponse;
import com.example.salinatrazable.dto.ResumenResponse;
import com.example.salinatrazable.repository.ComunidadSalineraRepository;
import com.example.salinatrazable.repository.FamiliaSalineraRepository;
import com.example.salinatrazable.repository.LoteSalArtesanalRepository;
import com.example.salinatrazable.repository.PedidoSelloRepository;
import com.example.salinatrazable.repository.PozaExtraccionRepository;
import com.example.salinatrazable.repository.ProductoSalRepository;
import com.example.salinatrazable.repository.SelloSeguridadQRRepository;
import com.example.salinatrazable.repository.VerificacionConsumidorRepository;
import com.example.salinatrazable.service.CatalogoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementacion del servicio de catalogo e indicadores.
 *
 * <p>Expone los contadores del sistema y la descripcion de los patrones aplicados, datos que
 * se usan en el panel de control y en la sustentacion del proyecto.</p>
 */
@Service
public class CatalogoServiceImpl implements CatalogoService {

    /** Repositorios y colaboradores usados para calcular los indicadores. */
    private final ComunidadSalineraRepository comunidadRepository;
    private final FamiliaSalineraRepository familiaRepository;
    private final PozaExtraccionRepository pozaRepository;
    private final LoteSalArtesanalRepository loteRepository;
    private final ProductoSalRepository productoRepository;
    private final SelloSeguridadQRRepository selloRepository;
    private final VerificacionConsumidorRepository verificacionRepository;
    private final PedidoSelloRepository pedidoRepository;

    /**
     * Crea el servicio con sus repositorios.
     *
     * @param comunidadRepository repositorio de comunidades
     * @param familiaRepository repositorio de familias
     * @param pozaRepository repositorio de pozas
     * @param loteRepository repositorio de lotes
     * @param productoRepository repositorio de productos
     * @param selloRepository repositorio de sellos
     * @param verificacionRepository repositorio de verificaciones
     * @param pedidoRepository repositorio de pedidos
     */
    public CatalogoServiceImpl(final ComunidadSalineraRepository comunidadRepository,
                               final FamiliaSalineraRepository familiaRepository,
                               final PozaExtraccionRepository pozaRepository,
                               final LoteSalArtesanalRepository loteRepository,
                               final ProductoSalRepository productoRepository,
                               final SelloSeguridadQRRepository selloRepository,
                               final VerificacionConsumidorRepository verificacionRepository,
                               final PedidoSelloRepository pedidoRepository) {
        this.comunidadRepository = comunidadRepository;
        this.familiaRepository = familiaRepository;
        this.pozaRepository = pozaRepository;
        this.loteRepository = loteRepository;
        this.productoRepository = productoRepository;
        this.selloRepository = selloRepository;
        this.verificacionRepository = verificacionRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComunidadResponse> listarComunidades() {
        return comunidadRepository.findAllByOrderByNombreAsc().stream()
                .map(this::aResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ResumenResponse resumen() {
        Map<String, Long> porEstado = new LinkedHashMap<>();
        for (EstadoLote estado : EstadoLote.values()) {
            porEstado.put(estado.name(), loteRepository.countByEstado(estado));
        }
        return new ResumenResponse(
                comunidadRepository.count(),
                familiaRepository.count(),
                pozaRepository.count(),
                loteRepository.count(),
                productoRepository.count(),
                selloRepository.count(),
                verificacionRepository.count(),
                pedidoRepository.count(),
                porEstado,
                List.of("Singleton", "Factory Method", "Decorator", "Strategy", "Builder",
                        "Facade", "Observer"));
    }

    @Override
    public List<PatronResponse> patrones() {
        return List.of(
                new PatronResponse("Singleton", "Creacional",
                        "Centralizar la generacion de codigos unicos de lote, sello, certificado y pedido.",
                        List.of("GeneradorCodigos")),
                new PatronResponse("Factory Method", "Creacional",
                        "Crear sellos distintos (estandar, gourmet, granel) sin condicionales en el servicio.",
                        List.of("CreadorSello", "CreadorSelloEstandar", "CreadorSelloGourmet",
                                "CreadorSelloGranel", "FabricaSellos")),
                new PatronResponse("Decorator", "Estructural",
                        "Agregar validacion de certificado, alerta de reuso y auditoria a la verificacion.",
                        List.of("ServicioVerificacion", "VerificacionBase", "VerificacionConCertificado",
                                "VerificacionConAlertaReuso", "VerificacionAuditada")),
                new PatronResponse("Strategy", "Comportamiento",
                        "Calcular el precio de los sellos segun el segmento del cliente y el volumen.",
                        List.of("EstrategiaPrecio", "PrecioConsumidorFinal", "PrecioDistribuidor",
                                "PrecioGastronomico", "CalculadoraPrecios")),
                new PatronResponse("Builder", "Creacional",
                        "Armar pedidos con datos obligatorios y opcionales de forma legible y validada.",
                        List.of("PedidoSelloBuilder", "PedidoSello", "DetallePedido")),
                new PatronResponse("Facade", "Estructural",
                        "Ejecutar el proceso completo de trazabilidad en una sola operacion.",
                        List.of("TrazabilidadFacade", "LoteService", "SelloService")),
                new PatronResponse("Observer", "Comportamiento",
                        "Notificar auditoria, avisos e indicadores cuando cambia un lote.",
                        List.of("PublicadorEventosLote", "ObservadorLote", "ObservadorAuditoria",
                                "ObservadorNotificacion", "ObservadorMetricas")));
    }

    /**
     * Convierte una comunidad en su DTO de respuesta.
     *
     * @param comunidad comunidad a convertir
     * @return DTO con la cantidad de familias
     */
    private ComunidadResponse aResponse(final ComunidadSalinera comunidad) {
        return new ComunidadResponse(comunidad.getId(), comunidad.getNombre(), comunidad.getDistrito(),
                comunidad.getProvincia(), comunidad.getRegion(), comunidad.getAltitudMsnm(),
                comunidad.getFamilias().size());
    }
}
