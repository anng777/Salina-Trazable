package com.example.salinatrazable.patterns.observer;

/**
 * Observador de eventos de lote (patrón <b>Observer</b>).
 *
 * <p><b>Problema:</b> cuando se registra, controla o certifica un lote hay varias tareas
 * interesadas en el mismo hecho (dejar auditoría, avisar al distribuidor, actualizar
 * indicadores). Si el servicio de lotes las llamara una por una, quedaría acoplado a todas y
 * cada tarea nueva obligaría a modificarlo.</p>
 *
 * <p><b>Solución:</b> el servicio solo publica el evento; cada observador decide qué hacer.
 * Agregar una tarea nueva es agregar un observador, sin tocar el servicio (abierto/cerrado).</p>
 */
public interface ObservadorLote {

    /**
     * Reacciona a un evento del ciclo de vida del lote.
     *
     * @param evento evento publicado por el sujeto
     */
    void actualizar(EventoLote evento);

    /**
     * Nombre del observador, usado en la documentación y en la respuesta del endpoint.
     *
     * @return nombre legible del observador
     */
    String getNombre();
}
