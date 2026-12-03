package com.example.salinatrazable.service.impl;

import com.example.salinatrazable.domain.FrascoSalArtesanal;
import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SacoSalArtesanal;
import com.example.salinatrazable.domain.enums.EstadoLote;
import com.example.salinatrazable.domain.enums.TipoProducto;
import com.example.salinatrazable.dto.CrearProductoRequest;
import com.example.salinatrazable.dto.ProductoResponse;
import com.example.salinatrazable.exception.RecursoNoEncontradoException;
import com.example.salinatrazable.exception.ReglaNegocioException;
import com.example.salinatrazable.mapper.ProductoMapper;
import com.example.salinatrazable.patterns.singleton.GeneradorCodigos;
import com.example.salinatrazable.repository.LoteSalArtesanalRepository;
import com.example.salinatrazable.repository.ProductoSalRepository;
import com.example.salinatrazable.service.ProductoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

/**
 * Implementacion del servicio de envasado.
 *
 * <p>Aplica dos reglas de negocio: un lote rechazado no se puede envasar y el codigo del
 * producto lo genera el Singleton a partir del codigo del lote.</p>
 */
@Service
public class ProductoServiceImpl implements ProductoService {

    /** Gramos que tiene un kilogramo. */
    private static final BigDecimal GRAMOS_POR_KG = BigDecimal.valueOf(1000);

    /** Repositorio de productos. */
    private final ProductoSalRepository productoRepository;

    /** Repositorio de lotes. */
    private final LoteSalArtesanalRepository loteRepository;

    /**
     * Crea el servicio.
     *
     * @param productoRepository repositorio de productos
     * @param loteRepository repositorio de lotes
     */
    public ProductoServiceImpl(final ProductoSalRepository productoRepository,
                               final LoteSalArtesanalRepository loteRepository) {
        this.productoRepository = productoRepository;
        this.loteRepository = loteRepository;
    }

    @Override
    @Transactional
    public ProductoResponse envasar(final Long loteId, final CrearProductoRequest request) {
        LoteSalArtesanal lote = loteRepository.findById(loteId)
                .orElseThrow(() -> new RecursoNoEncontradoException("lote", loteId));
        if (lote.getEstado() == EstadoLote.RECHAZADO) {
            throw new ReglaNegocioException("El lote " + lote.getCodigoLote()
                    + " fue rechazado y no se puede envasar");
        }
        String codigo = GeneradorCodigos.getInstancia()
                .generarCodigoProducto(lote.getCodigoLote());
        ProductoSal producto;
        if (request.tipo() == TipoProducto.FRASCO) {
            String material = request.materialEnvase() == null || request.materialEnvase().isBlank()
                    ? "VIDRIO" : request.materialEnvase();
            producto = new FrascoSalArtesanal(codigo, request.pesoGramos(), LocalDate.now(), material);
        } else {
            BigDecimal pesoKg = request.pesoNetoKg() != null ? request.pesoNetoKg()
                    : BigDecimal.valueOf(request.pesoGramos())
                            .divide(GRAMOS_POR_KG, 2, RoundingMode.HALF_UP);
            producto = new SacoSalArtesanal(codigo, request.pesoGramos(), LocalDate.now(),
                    "POLIPROPILENO", pesoKg);
        }
        producto.setLote(lote);
        return ProductoMapper.toResponse(productoRepository.save(producto));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listar() {
        return productoRepository.findAll().stream()
                .map(ProductoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listarPorLote(final Long loteId) {
        return productoRepository.findByLoteId(loteId).stream()
                .map(ProductoMapper::toResponse)
                .toList();
    }
}
