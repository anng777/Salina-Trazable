package com.example.salinatrazable.patterns.factory;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.TipoProducto;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.exception.ReglaNegocioException;
import org.springframework.stereotype.Component;

/**
 * Creador concreto de sellos gourmet.
 *
 * <p>Ademas de exigir un frasco, valida que el lote cuente con certificado gourmet: un
 * sello gourmet sobre un lote sin certificar seria un fraude para el consumidor.</p>
 */
@Component
public class CreadorSelloGourmet extends CreadorSelloBase {

    /** Prefijo del codigo legible de este tipo de sello. */
    private static final String PREFIJO = "GOU";

    @Override
    public boolean soporta(final TipoSello tipo) {
        return tipo == TipoSello.GOURMET;
    }

    @Override
    public SelloSeguridadQR crear(final ProductoSal producto, final String urlBase) {
        validarPresentacion(producto, TipoProducto.FRASCO);
        if (producto.getLote() == null || producto.getLote().getCertificado() == null) {
            throw new ReglaNegocioException(
                    "No se puede emitir un sello gourmet: el lote no tiene certificado gourmet");
        }
        return construir(producto, urlBase, TipoSello.GOURMET, PREFIJO);
    }

    @Override
    public String getDescripcion() {
        return "Sello gourmet para frascos de lotes certificados";
    }
}
