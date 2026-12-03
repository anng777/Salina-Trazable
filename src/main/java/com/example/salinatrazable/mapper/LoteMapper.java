package com.example.salinatrazable.mapper;

import com.example.salinatrazable.domain.CertificadoGourmet;
import com.example.salinatrazable.domain.ComunidadSalinera;
import com.example.salinatrazable.domain.FamiliaSalinera;
import com.example.salinatrazable.domain.LoteSalArtesanal;
import com.example.salinatrazable.domain.PozaExtraccion;
import com.example.salinatrazable.dto.LoteResponse;

import java.time.LocalDate;

/**
 * Convierte entidades {@link LoteSalArtesanal} en DTOs de respuesta.
 *
 * <p>Mantiene la logica de presentacion fuera de los servicios y evita exponer entidades
 * JPA directamente en la API (con sus relaciones circulares).</p>
 */
public final class LoteMapper {

    private LoteMapper() {
    }

    /**
     * Convierte un lote en su DTO de respuesta.
     *
     * @param lote lote a convertir
     * @return DTO con los datos de trazabilidad del lote
     */
    public static LoteResponse toResponse(final LoteSalArtesanal lote) {
        PozaExtraccion poza = lote.getPoza();
        FamiliaSalinera familia = poza == null ? null : poza.getFamilia();
        ComunidadSalinera comunidad = familia == null ? null : familia.getComunidad();
        CertificadoGourmet certificado = lote.getCertificado();
        boolean vigente = certificado != null && certificado.estaVigente(LocalDate.now());
        return new LoteResponse(
                lote.getId(),
                lote.getCodigoLote(),
                poza == null ? null : poza.getNombre(),
                familia == null ? null : familia.getNombre() + " " + familia.getApellido(),
                comunidad == null ? null : comunidad.getNombre(),
                lote.getFechaProduccion(),
                lote.getFechaEnvasado(),
                lote.getCantidadKg(),
                lote.getTipoSal(),
                lote.getEstado().name(),
                lote.getProductos().size(),
                vigente);
    }
}
