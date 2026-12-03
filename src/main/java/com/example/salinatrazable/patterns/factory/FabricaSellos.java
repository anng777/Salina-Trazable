package com.example.salinatrazable.patterns.factory;

import com.example.salinatrazable.domain.ProductoSal;
import com.example.salinatrazable.domain.SelloSeguridadQR;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.exception.ReglaNegocioException;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Fabrica de sellos: selecciona el creador adecuado segun el tipo solicitado.
 *
 * <p>Esta clase es el punto unico de creacion de sellos. Spring inyecta todas las
 * implementaciones de {@link CreadorSello}; para agregar un nuevo tipo de sello basta con
 * crear un nuevo {@code @Component} que implemente el contrato, sin tocar esta fabrica
 * (principio abierto/cerrado).</p>
 */
@Component
public class FabricaSellos {

    /** Creadores disponibles inyectados por Spring. */
    private final List<CreadorSello> creadores;

    /**
     * Crea la fabrica con todos los creadores registrados.
     *
     * @param creadores creadores de sellos disponibles
     */
    public FabricaSellos(final List<CreadorSello> creadores) {
        this.creadores = List.copyOf(creadores);
    }

    /**
     * Crea un sello del tipo solicitado para el producto indicado.
     *
     * @param tipo tipo de sello requerido
     * @param producto producto que recibira el sello
     * @param urlBase URL base del servicio de verificacion
     * @return sello generado
     * @throws ReglaNegocioException si no existe un creador para el tipo solicitado
     */
    public SelloSeguridadQR crear(final TipoSello tipo, final ProductoSal producto, final String urlBase) {
        return creadores.stream()
                .filter(creador -> creador.soporta(tipo))
                .findFirst()
                .orElseThrow(() -> new ReglaNegocioException(
                        "No existe un creador de sellos registrado para el tipo " + tipo))
                .crear(producto, urlBase);
    }

    /**
     * Lista las descripciones de los creadores disponibles (usado en el endpoint de patrones).
     *
     * @return descripciones de los creadores registrados
     */
    public List<String> descripciones() {
        return creadores.stream().map(CreadorSello::getDescripcion).toList();
    }
}
