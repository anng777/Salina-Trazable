package com.example.salinatrazable.service.impl;

import com.example.salinatrazable.domain.Cliente;
import com.example.salinatrazable.domain.ClienteGastronomico;
import com.example.salinatrazable.domain.ConsumidorFinal;
import com.example.salinatrazable.domain.Despacho;
import com.example.salinatrazable.domain.Distribuidor;
import com.example.salinatrazable.domain.PedidoSello;
import com.example.salinatrazable.domain.enums.EstadoPedido;
import com.example.salinatrazable.domain.enums.TipoEvento;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.dto.CotizacionResponse;
import com.example.salinatrazable.dto.CotizarPedidoRequest;
import com.example.salinatrazable.dto.CrearPedidoRequest;
import com.example.salinatrazable.dto.ItemPedidoRequest;
import com.example.salinatrazable.dto.PedidoResponse;
import com.example.salinatrazable.exception.RecursoNoEncontradoException;
import com.example.salinatrazable.exception.ReglaNegocioException;
import com.example.salinatrazable.mapper.PedidoMapper;
import com.example.salinatrazable.patterns.builder.PedidoSelloBuilder;
import com.example.salinatrazable.patterns.singleton.GeneradorCodigos;
import com.example.salinatrazable.patterns.strategy.CalculadoraPrecios;
import com.example.salinatrazable.patterns.strategy.EstrategiaPrecio;
import com.example.salinatrazable.repository.ClienteRepository;
import com.example.salinatrazable.repository.PedidoSelloRepository;
import com.example.salinatrazable.service.AuditoriaService;
import com.example.salinatrazable.service.PedidoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Implementacion del servicio de pedidos de sellos.
 *
 * <p>El calculo de precios se delega en {@link CalculadoraPrecios} (patron Strategy) y los
 * numeros de pedido y guia se obtienen del Singleton {@link GeneradorCodigos}.</p>
 */
@Service
public class PedidoServiceImpl implements PedidoService {

    /** Precio de lista por tipo de sello, en soles. */
    private static final Map<TipoSello, BigDecimal> PRECIOS = Map.of(
            TipoSello.ESTANDAR, new BigDecimal("0.80"),
            TipoSello.GOURMET, new BigDecimal("1.50"),
            TipoSello.GRANEL, new BigDecimal("0.45"));

    /** Longitud del RUC peruano. */
    private static final int LONGITUD_RUC = 11;

    /** Repositorio de pedidos. */
    private final PedidoSelloRepository pedidoRepository;

    /** Repositorio de clientes. */
    private final ClienteRepository clienteRepository;

    /** Contexto del patron Strategy. */
    private final CalculadoraPrecios calculadoraPrecios;

    /** Servicio de auditoria. */
    private final AuditoriaService auditoriaService;

    /**
     * Crea el servicio.
     *
     * @param pedidoRepository repositorio de pedidos
     * @param clienteRepository repositorio de clientes
     * @param calculadoraPrecios calculadora de precios
     * @param auditoriaService servicio de auditoria
     */
    public PedidoServiceImpl(final PedidoSelloRepository pedidoRepository,
                             final ClienteRepository clienteRepository,
                             final CalculadoraPrecios calculadoraPrecios,
                             final AuditoriaService auditoriaService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.calculadoraPrecios = calculadoraPrecios;
        this.auditoriaService = auditoriaService;
    }

    @Override
    @Transactional(readOnly = true)
    public CotizacionResponse cotizar(final CotizarPedidoRequest request) {
        int cantidad = request.cantidad();
        BigDecimal precioBase = precioBase(request.tipoSello());
        EstrategiaPrecio estrategia = calculadoraPrecios.obtener(request.tipoCliente());
        BigDecimal unitario = estrategia.calcularPrecioUnitario(precioBase, cantidad);
        BigDecimal total = unitario.multiply(BigDecimal.valueOf(cantidad)).setScale(2, RoundingMode.HALF_UP);
        return new CotizacionResponse(request.tipoSello().name(), cantidad, precioBase, unitario,
                estrategia.getDescuentoPorcentaje(cantidad), total, estrategia.getNombre());
    }

    @Override
    @Transactional
    public PedidoResponse crear(final CrearPedidoRequest request) {
        Cliente cliente = clienteRepository.findByCorreoIgnoreCase(request.correoCliente())
                .orElseGet(() -> clienteRepository.save(construirCliente(request)));
        EstrategiaPrecio estrategia = calculadoraPrecios.obtener(cliente.getTipoCliente());
        PedidoSelloBuilder builder = new PedidoSelloBuilder(
                GeneradorCodigos.getInstancia().generarNumeroPedido(), LocalDate.now())
                .conCliente(cliente)
                .conObservacion(request.observacion());
        for (ItemPedidoRequest item : request.items()) {
            BigDecimal unitario = estrategia.calcularPrecioUnitario(precioBase(item.tipoSello()),
                    item.cantidad());
            builder.conLinea(item.tipoSello(), item.cantidad(), unitario);
        }
        PedidoSello guardado = pedidoRepository.save(builder.construir());
        auditoriaService.registrar(TipoEvento.PEDIDO,
                "Pedido " + guardado.getNumeroPedido() + " registrado para " + cliente.getNombre()
                        + " por un total de " + guardado.getTotal(),
                "PedidoSello", guardado.getId());
        return PedidoMapper.toResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PedidoResponse> listar() {
        return pedidoRepository.findAllByOrderByFechaSolicitudDesc().stream()
                .map(PedidoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public PedidoResponse atender(final Long id) {
        PedidoSello pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("pedido", id));
        if (pedido.getEstado() == EstadoPedido.ATENDIDO) {
            throw new ReglaNegocioException("El pedido " + pedido.getNumeroPedido() + " ya fue atendido");
        }
        if (pedido.getEstado() == EstadoPedido.CANCELADO) {
            throw new ReglaNegocioException("El pedido " + pedido.getNumeroPedido() + " está cancelado");
        }
        pedido.cambiarEstado(EstadoPedido.ATENDIDO);
        Despacho despacho = new Despacho(GeneradorCodigos.getInstancia().generarNumeroGuia(),
                "Direccion registrada por el cliente");
        despacho.setPedido(pedido);
        pedido.setDespacho(despacho);
        PedidoSello guardado = pedidoRepository.save(pedido);
        auditoriaService.registrar(TipoEvento.DESPACHO,
                "Pedido " + guardado.getNumeroPedido() + " atendido con la guia "
                        + despacho.getNumeroGuia(),
                "Despacho", guardado.getId());
        return PedidoMapper.toResponse(guardado);
    }

    /**
     * Construye el cliente segun el segmento solicitado.
     *
     * @param request datos del pedido
     * @return cliente listo para persistir
     */
    private Cliente construirCliente(final CrearPedidoRequest request) {
        return switch (request.tipoCliente()) {
            case DISTRIBUIDOR -> new Distribuidor(request.nombreCliente(), request.correoCliente(),
                    rucDe(request), request.nombreCliente(), "COBERTURA NACIONAL");
            case GASTRONOMICO -> new ClienteGastronomico(request.nombreCliente(), request.correoCliente(),
                    request.nombreCliente(), "COCINA CONTEMPORANEA");
            default -> new ConsumidorFinal(request.nombreCliente(), request.correoCliente());
        };
    }

    /**
     * Devuelve el RUC del pedido o genera uno interno cuando no se informa.
     *
     * @param request datos del pedido
     * @return RUC de once caracteres
     */
    private String rucDe(final CrearPedidoRequest request) {
        if (request.documento() != null && !request.documento().isBlank()) {
            return request.documento();
        }
        long secuencia = Math.abs(System.nanoTime() % 100_000_000L);
        return String.format("RUC%08d", secuencia).substring(0, LONGITUD_RUC);
    }

    /**
     * Devuelve el precio de lista de un tipo de sello.
     *
     * @param tipo tipo de sello
     * @return precio de lista
     */
    private BigDecimal precioBase(final TipoSello tipo) {
        return PRECIOS.getOrDefault(tipo, BigDecimal.ONE);
    }
}
