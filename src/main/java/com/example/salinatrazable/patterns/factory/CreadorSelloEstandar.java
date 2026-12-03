package com.example.salinatrazable.patterns.factory;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.TipoProducto;
import com.example.salinatrazable.domain.enums.TipoSello;
import org.springframework.stereotype.Component;

/**
 * Creador concreto de sellos estandar para frascos de sal marina.
 */
@Component
public class CreadorSelloEstandar extends CreadorSelloBase {

    /** Prefijo del codigo legible de este tipo de sello. */
    private static final String PREFIJO = "EST";

    @Override
    public boolean soporta(final TipoSello tipo) {
        return tipo == TipoSello.ESTANDAR;
    }

    @Override
    public SelloSeguridadQR crear(final ProductoSal producto, final String urlBase) {
        validarPresentacion(producto, TipoProducto.FRASCO);
        return construir(producto, urlBase, TipoSello.ESTANDAR, PREFIJO);
    }

    @Override
    public String getDescripcion() {
        return "Sello estandar para frascos de sal marina";
    }
}
