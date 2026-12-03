package com.example.salinatrazable.controller;

import com.example.salinatrazable.dto.CrearProductoRequest;
import com.example.salinatrazable.dto.ProductoResponse;
import com.example.salinatrazable.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * API REST del envasado: convierte lotes en productos listos para sellar.
 */
@RestController
@RequestMapping("/api")
@Tag(name = "Productos", description = "Envasado de lotes en frascos y sacos")
public class ProductoController {

    /** Servicio de envasado. */
    private final ProductoService productoService;

    /**
     * Crea el controlador.
     *
     * @param productoService servicio de envasado
     */
    public ProductoController(final ProductoService productoService) {
        this.productoService = productoService;
    }

    /**
     * Envasa un lote en la presentacion indicada.
     *
     * @param loteId identificador del lote
     * @param request datos del envase
     * @return producto creado con estado 201
     */
    @PostMapping("/lotes/{loteId}/productos")
    @Operation(summary = "Envasa un lote (frasco o saco)",
            description = "Paso previo al sello: el QR se adhiere a un producto, no al lote. "
                    + "El codigo del producto lo genera el Singleton a partir del codigo del lote.")
    public ResponseEntity<ProductoResponse> envasar(@PathVariable final Long loteId,
                                                    @Valid @RequestBody final CrearProductoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoService.envasar(loteId, request));
    }

    /**
     * Lista todos los productos envasados.
     *
     * @return productos registrados
     */
    @GetMapping("/productos")
    @Operation(summary = "Lista los productos envasados")
    public List<ProductoResponse> listar() {
        return productoService.listar();
    }

    /**
     * Lista los productos de un lote.
     *
     * @param loteId identificador del lote
     * @return productos del lote
     */
    @GetMapping("/lotes/{loteId}/productos")
    @Operation(summary = "Lista los productos de un lote")
    public List<ProductoResponse> listarPorLote(@PathVariable final Long loteId) {
        return productoService.listarPorLote(loteId);
    }
}
