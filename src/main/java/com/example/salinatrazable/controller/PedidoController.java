package com.example.salinatrazable.controller;

import com.example.salinatrazable.dto.CotizacionResponse;
import com.example.salinatrazable.dto.CotizarPedidoRequest;
import com.example.salinatrazable.dto.CrearPedidoRequest;
import com.example.salinatrazable.dto.PedidoResponse;
import com.example.salinatrazable.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * API REST de pedidos de sellos.
 */
@RestController
@RequestMapping("/api/pedidos")
@Tag(name = "Pedidos", description = "Cotizacion y atencion de pedidos de sellos")
public class PedidoController {

    /** Servicio de pedidos. */
    private final PedidoService pedidoService;

    /**
     * Crea el controlador.
     *
     * @param pedidoService servicio de pedidos
     */
    public PedidoController(final PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    /**
     * Cotiza un pedido aplicando la estrategia de precio.
     *
     * @param request datos de la cotizacion
     * @return cotizacion con precio unitario y total
     */
    @PostMapping("/cotizar")
    @Operation(summary = "Cotiza un pedido de sellos",
            description = "Aplica el patron Strategy: consumidor final, distribuidor o gastronomico, "
                    + "con descuento adicional por volumen.")
    public CotizacionResponse cotizar(@Valid @RequestBody final CotizarPedidoRequest request) {
        return pedidoService.cotizar(request);
    }

    /**
     * Registra un pedido de sellos.
     *
     * @param request datos del pedido
     * @return pedido registrado
     */
    @PostMapping
    @Operation(summary = "Registra un pedido de sellos")
    public ResponseEntity<PedidoResponse> crear(@Valid @RequestBody final CrearPedidoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.crear(request));
    }

    /**
     * Lista los pedidos registrados.
     *
     * @return pedidos del mas reciente al mas antiguo
     */
    @GetMapping
    @Operation(summary = "Lista los pedidos registrados")
    public List<PedidoResponse> listar() {
        return pedidoService.listar();
    }

    /**
     * Atiende un pedido y genera su despacho.
     *
     * @param id identificador del pedido
     * @return pedido atendido con su guia de despacho
     */
    @PatchMapping("/{id}/atender")
    @Operation(summary = "Atiende un pedido y genera el despacho")
    public PedidoResponse atender(@PathVariable final Long id) {
        return pedidoService.atender(id);
    }
}
