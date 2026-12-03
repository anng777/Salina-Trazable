package com.example.salinatrazable.patterns.observer;

import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Observador que cuenta los eventos por tipo para alimentar los indicadores del sistema.
 */
@Component
public class ObservadorMetricas implements ObservadorLote {

    /** Contadores por tipo de evento. */
    private final Map<String, AtomicInteger> contadores = new ConcurrentHashMap<>();

    @Override
    public void actualizar(final EventoLote evento) {
        contadores.computeIfAbsent(evento.tipo().name(), clave -> new AtomicInteger())
                .incrementAndGet();
    }

    @Override
    public String getNombre() {
        return "ObservadorMetricas";
    }

    /**
     * Devuelve los contadores por tipo de evento.
     *
     * @return mapa ordenado con el total de eventos por tipo
     */
    public Map<String, Integer> resumen() {
        Map<String, Integer> resultado = new LinkedHashMap<>();
        contadores.forEach((clave, valor) -> resultado.put(clave, valor.get()));
        return resultado;
    }
}
