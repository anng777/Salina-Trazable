package com.example.salinatrazable.patterns.decorator;

import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.PozaExtraccion;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.VerificacionConsumidor;
import com.example.salinatrazable.domain.enums.CanalVerificacion;
import com.example.salinatrazable.domain.enums.EstadoSello;
import com.example.salinatrazable.domain.enums.ResultadoVerificacion;
import com.example.salinatrazable.dto.ResultadoVerificacionDTO;
import com.example.salinatrazable.repository.SelloSeguridadQRRepository;
import com.example.salinatrazable.repository.VerificacionConsumidorRepository;

import java.util.Optional;

/**
 * Componente base del patron Decorator: resuelve el token y registra el escaneo.
 *
 * <p>Es la unica clase que conoce la base de datos. Los decoradores se limitan a enriquecer
 * su resultado, por lo que cada responsabilidad queda aislada y se puede probar por separado.</p>
 */
public class VerificacionBase implements ServicioVerificacion {

    /** Repositorio de sellos. */
    private final SelloSeguridadQRRepository selloRepository;

    /** Repositorio de verificaciones. */
    private final VerificacionConsumidorRepository verificacionRepository;

    /**
     * Crea el componente base.
     *
     * @param selloRepository repositorio de sellos
     * @param verificacionRepository repositorio de verificaciones
     */
    public VerificacionBase(final SelloSeguridadQRRepository selloRepository,
                            final VerificacionConsumidorRepository verificacionRepository) {
        this.selloRepository = selloRepository;
        this.verificacionRepository = verificacionRepository;
    }

    @Override
    public ResultadoVerificacionDTO verificar(final String token, final CanalVerificacion canal,
                                              final String direccionIp) {
        Optional<SelloSeguridadQR> encontrado = selloRepository.findByToken(token);
        if (encontrado.isEmpty()) {
            ResultadoVerificacionDTO noEncontrado = new ResultadoVerificacionDTO(
                    ResultadoVerificacion.NO_ENCONTRADO,
                    "El código QR no corresponde a un sello emitido por SalinaTrazable.");
            noEncontrado.setToken(token);
            noEncontrado.agregarValidacion("TOKEN_NO_REGISTRADO");
            return noEncontrado;
        }
        SelloSeguridadQR sello = encontrado.get();
        int escaneos = sello.registrarEscaneo();
        boolean anulado = sello.getEstado() == EstadoSello.ANULADO;
        ResultadoVerificacion estado = anulado
                ? ResultadoVerificacion.ANULADO
                : ResultadoVerificacion.AUTENTICO;
        String mensaje = anulado
                ? "El sello fue anulado por la familia salinera: el producto no debe comercializarse."
                : "Producto auténtico: el sello pertenece a un lote registrado en SalinaTrazable.";

        VerificacionConsumidor verificacion = new VerificacionConsumidor(canal, direccionIp, estado, mensaje);
        verificacion.setSello(sello);
        verificacionRepository.save(verificacion);

        ResultadoVerificacionDTO dto = new ResultadoVerificacionDTO(estado, mensaje);
        dto.setToken(token);
        dto.setCodigoSello(sello.getCodigoSello());
        dto.setEscaneos(escaneos);
        dto.agregarValidacion(anulado ? "SELLO_ANULADO" : "SELLO_ACTIVO");
        completarDatosDelLote(dto, sello);
        return dto;
    }

    /**
     * Copia al resultado los datos de trazabilidad del lote, la familia y la comunidad.
     *
     * @param dto resultado en construccion
     * @param sello sello verificado
     */
    private void completarDatosDelLote(final ResultadoVerificacionDTO dto, final SelloSeguridadQR sello) {
        if (sello.getProducto() == null) {
            return;
        }
        LoteSalArtesanal lote = sello.getProducto().getLote();
        if (lote == null) {
            return;
        }
        dto.setIdLote(lote.getId());
        dto.setCodigoLote(lote.getCodigoLote());
        dto.setTipoSal(lote.getTipoSal().name());
        PozaExtraccion poza = lote.getPoza();
        if (poza != null && poza.getFamilia() != null) {
            dto.setFamilia(poza.getFamilia().getNombre() + " " + poza.getFamilia().getApellido());
            if (poza.getFamilia().getComunidad() != null) {
                dto.setComunidad(poza.getFamilia().getComunidad().getNombre());
            }
        }
    }
}
