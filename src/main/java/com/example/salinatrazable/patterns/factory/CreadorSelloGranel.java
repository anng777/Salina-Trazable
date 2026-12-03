package com.example.salinatrazable.patterns.factory;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.TipoProducto;
import com.example.salinatrazable.domain.enums.TipoSello;
import org.springframework.stereotype.Component;

/**
 * Creador concreto de sellos para sacos de sal a granel.
 */
@Component
public class CreadorSelloGranel extends CreadorSelloBase {

    /** Prefijo del codigo legible de este tipo de sello. */
    private static final String PREFIJO = "GRA";

    @Override
    public boolean soporta(final TipoSello tipo) {
        return tipo == TipoSello.GRANEL;
    }

    @Override
    public SelloSeguridadQR crear(final ProductoSal producto, final String urlBase) {
        validarPresentacion(producto, TipoProducto.SACO);
        return construir(producto, urlBase, TipoSello.GRANEL, PREFIJO);
    }

    @Override
    public String getDescripcion() {
        return "Sello de trazabilidad para sacos de sal a granel";
    }
}
