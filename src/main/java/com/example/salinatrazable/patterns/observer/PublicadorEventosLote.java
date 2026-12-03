package com.example.salinatrazable.patterns.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Sujeto observable: publica los eventos de lote a todos los observadores registrados.
 *
 * <p>Spring inyecta las implementaciones de {@link ObservadorLote}, de modo que agregar un
 * observador nuevo no requiere modificar esta clase ni el servicio de lotes.</p>
 */
@Component
public class PublicadorEventosLote {

    /** Registro de eventos de la aplicación. */
    private static final Logger LOG = LoggerFactory.getLogger(PublicadorEventosLote.class);

    /** Observadores registrados. */
    private final List<ObservadorLote> observadores;

    /**
     * Crea el publicador con los observadores disponibles.
     *
     * @param observadores observadores inyectados por Spring
     */
    public PublicadorEventosLote(final List<ObservadorLote> observadores) {
        this.observadores = List.copyOf(observadores);
    }

    /**
     * Publica un evento a todos los observadores.
     *
     * <p>Si un observador falla, el resto continúa: la notificación no debe comprometer la
     * operación de negocio que ya se completó.</p>
     *
     * @param evento evento a publicar
     */
    public void publicar(final EventoLote evento) {
        for (ObservadorLote observador : observadores) {
            try {
                observador.actualizar(evento);
            } catch (RuntimeException excepcion) {
                LOG.warn("El observador {} fallo al procesar el evento {}: {}", observador.getNombre(),
                        evento.tipo(), excepcion.getMessage());
            }
        }
    }

    /**
     * Lista los observadores registrados.
     *
     * @return nombres de los observadores
     */
    public List<String> nombresObservadores() {
        return observadores.stream().map(ObservadorLote::getNombre).toList();
    }
}
