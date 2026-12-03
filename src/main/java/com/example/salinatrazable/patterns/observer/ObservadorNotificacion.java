package com.example.salinatrazable.patterns.observer;

import com.example.salinatrazable.dto.NotificacionResponse;
import org.springframework.stereotype.Component;

import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;

/**
 * Observador que genera avisos para la familia salinera y el distribuidor.
 *
 * <p>En producción estos avisos se enviarían por correo o mensajería; aquí se conservan en
 * memoria para poder demostrar el patrón desde la API.</p>
 */
@Component
public class ObservadorNotificacion implements ObservadorLote {

    /** Cantidad máxima de avisos que se conservan. */
    private static final int MAXIMO_AVISOS = 50;

    /** Avisos generados, del más reciente al más antiguo. */
    private final Deque<NotificacionResponse> avisos = new ConcurrentLinkedDeque<>();

    @Override
    public void actualizar(final EventoLote evento) {
        String mensaje = String.format("[%s] %s: %s", evento.tipo(), evento.codigoLote(),
                evento.descripcion());
        avisos.addFirst(new NotificacionResponse(getNombre(), mensaje, evento.fecha()));
        while (avisos.size() > MAXIMO_AVISOS) {
            avisos.removeLast();
        }
    }

    @Override
    public String getNombre() {
        return "ObservadorNotificacion";
    }

    /**
     * Devuelve los últimos avisos generados.
     *
     * @return avisos del más reciente al más antiguo
     */
    public List<NotificacionResponse> ultimosAvisos() {
        return List.copyOf(avisos);
    }
}
