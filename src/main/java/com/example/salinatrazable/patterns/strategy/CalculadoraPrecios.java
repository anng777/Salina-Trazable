package com.example.salinatrazable.patterns.strategy;

import com.example.salinatrazable.domain.enums.TipoCliente;
import com.example.salinatrazable.exception.ReglaNegocioException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Contexto del patron Strategy: elige y aplica la politica de precio adecuada.
 *
 * <p>El servicio de pedidos solo conoce este contexto; no sabe que estrategia concreta se
 * aplica. Spring inyecta todas las implementaciones de {@link EstrategiaPrecio} y el
 * contexto selecciona la que corresponde al tipo de cliente.</p>
 */
@Component
public class CalculadoraPrecios {

    /** Estrategias disponibles inyectadas por Spring. */
    private final List<EstrategiaPrecio> estrategias;

    /**
     * Crea la calculadora con las estrategias registradas.
     *
     * @param estrategias estrategias de precio disponibles
     */
    public CalculadoraPrecios(final List<EstrategiaPrecio> estrategias) {
        this.estrategias = List.copyOf(estrategias);
    }

    /**
     * Obtiene la estrategia asociada a un tipo de cliente.
     *
     * @param tipoCliente segmento del cliente
     * @return estrategia de precio correspondiente
     * @throws ReglaNegocioException si no hay estrategia para el segmento
     */
    public EstrategiaPrecio obtener(final TipoCliente tipoCliente) {
        return estrategias.stream()
                .filter(estrategia -> estrategia.getTipoCliente() == tipoCliente)
                .findFirst()
                .orElseThrow(() -> new ReglaNegocioException(
                        "No existe una estrategia de precio para el tipo de cliente " + tipoCliente));
    }

    /**
     * Calcula el precio unitario aplicando la estrategia del segmento.
     *
     * @param tipoCliente segmento del cliente
     * @param precioBase precio de lista del sello
     * @param cantidad cantidad solicitada
     * @return precio unitario final
     */
    public BigDecimal calcularPrecioUnitario(final TipoCliente tipoCliente, final BigDecimal precioBase,
                                             final int cantidad) {
        return obtener(tipoCliente).calcularPrecioUnitario(precioBase, cantidad);
    }

    /**
     * Lista los nombres de las estrategias disponibles.
     *
     * @return nombres de las politicas de precio
     */
    public List<String> nombres() {
        return estrategias.stream().map(EstrategiaPrecio::getNombre).toList();
    }
}
