package com.example.salinatrazable.service.impl;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.TipoEvento;
import com.example.salinatrazable.dto.GenerarSelloRequest;
import com.example.salinatrazable.dto.SelloResponse;
import com.example.salinatrazable.exception.RecursoNoEncontradoException;
import com.example.salinatrazable.exception.ReglaNegocioException;
import com.example.salinatrazable.mapper.SelloMapper;
import com.example.salinatrazable.patterns.factory.FabricaSellos;
import com.example.salinatrazable.repository.ProductoSalRepository;
import com.example.salinatrazable.repository.SelloSeguridadQRRepository;
import com.example.salinatrazable.service.AuditoriaService;
import com.example.salinatrazable.service.SelloService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementacion del servicio de sellos QR.
 *
 * <p>El servicio no decide como se construye un sello: delega en la fabrica
 * ({@link FabricaSellos}), que a su vez usa el creador adecuado segun el tipo. Asi el
 * servicio queda cerrado a modificaciones y abierto a nuevos tipos de sello.</p>
 */
@Service
public class SelloServiceImpl implements SelloService {

    /** Repositorio de productos. */
    private final ProductoSalRepository productoRepository;

    /** Repositorio de sellos. */
    private final SelloSeguridadQRRepository selloRepository;

    /** Fabrica de sellos (patron Factory Method). */
    private final FabricaSellos fabricaSellos;

    /** Servicio de auditoria. */
    private final AuditoriaService auditoriaService;

    /** URL base usada para construir la URL publica de verificacion. */
    private final String urlBase;

    /**
     * Crea el servicio.
     *
     * @param productoRepository repositorio de productos
     * @param selloRepository repositorio de sellos
     * @param fabricaSellos fabrica de sellos
     * @param auditoriaService servicio de auditoria
     * @param urlBase URL base de verificacion configurada
     */
    public SelloServiceImpl(final ProductoSalRepository productoRepository,
                            final SelloSeguridadQRRepository selloRepository,
                            final FabricaSellos fabricaSellos,
                            final AuditoriaService auditoriaService,
                            @Value("${salinatrazable.url-base:http://localhost:8080}") final String urlBase) {
        this.productoRepository = productoRepository;
        this.selloRepository = selloRepository;
        this.fabricaSellos = fabricaSellos;
        this.auditoriaService = auditoriaService;
        this.urlBase = urlBase;
    }

    @Override
    @Transactional
    public SelloResponse generar(final GenerarSelloRequest request) {
        ProductoSal producto = productoRepository.findById(request.productoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("producto", request.productoId()));
        if (producto.getSello() != null) {
            throw new ReglaNegocioException("El producto " + producto.getCodigoProducto()
                    + " ya tiene un sello QR asignado");
        }
        SelloSeguridadQR sello = fabricaSellos.crear(request.tipoSello(), producto, urlBase);
        sello.activar();
        SelloSeguridadQR guardado = selloRepository.save(sello);
        auditoriaService.registrar(TipoEvento.GENERACION_SELLO,
                "Sello " + guardado.getCodigoSello() + " generado para el producto "
                        + producto.getCodigoProducto(),
                "SelloSeguridadQR", guardado.getId());
        return SelloMapper.toResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SelloResponse> listar() {
        return selloRepository.findAll().stream()
                .map(SelloMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SelloResponse obtenerPorToken(final String token) {
        SelloSeguridadQR sello = selloRepository.findByToken(token)
                .orElseThrow(() -> new RecursoNoEncontradoException("sello con token", token));
        return SelloMapper.toResponse(sello);
    }
}
