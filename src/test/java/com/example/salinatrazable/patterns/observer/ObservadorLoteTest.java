package com.example.salinatrazable.patterns.observer;

import com.example.salinatrazable.domain.enums.TipoEvento;
import com.example.salinatrazable.dto.NotificacionResponse;
import com.example.salinatrazable.service.AuditoriaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

/**
 * Pruebas del patron Observer sobre los eventos de lote.
 */
class ObservadorLoteTest {

    /** Observador de notificaciones real. */
    private ObservadorNotificacion notificacion;

    /** Observador de metricas real. */
    private ObservadorMetricas metricas;

    /** Servicio de auditoria simulado. */
    private AuditoriaService auditoria;

    @BeforeEach
    void setUp() {
        notificacion = new ObservadorNotificacion();
        metricas = new ObservadorMetricas();
        auditoria = mock(AuditoriaService.class);
    }

    @Test
    @DisplayName("Todos los observadores reciben el evento publicado")
    void todosLosObservadoresRecibenElEvento() {
        PublicadorEventosLote publicador = new PublicadorEventosLote(List.of(
                new ObservadorAuditoria(auditoria), notificacion, metricas));

        publicador.publicar(EventoLote.de(TipoEvento.REGISTRO_LOTE, "LOT-MARAS-2026-0001", 1L,
                "Lote registrado en la poza POZ-001"));

        verify(auditoria).registrar(eq(TipoEvento.REGISTRO_LOTE), any(), any(), eq(1L));
        assertThat(notificacion.ultimosAvisos()).hasSize(1);
        assertThat(notificacion.ultimosAvisos().get(0).mensaje()).contains("LOT-MARAS-2026-0001");
        assertThat(metricas.resumen()).containsEntry("REGISTRO_LOTE", 1);
    }

    @Test
    @DisplayName("El observador de metricas acumula eventos por tipo")
    void acumulaEventosPorTipo() {
        PublicadorEventosLote publicador = new PublicadorEventosLote(List.of(metricas));

        publicador.publicar(EventoLote.de(TipoEvento.REGISTRO_LOTE, "L1", 1L, "registro"));
        publicador.publicar(EventoLote.de(TipoEvento.CERTIFICACION, "L1", 1L, "certificacion"));
        publicador.publicar(EventoLote.de(TipoEvento.CERTIFICACION, "L2", 2L, "certificacion"));

        assertThat(metricas.resumen()).containsEntry("REGISTRO_LOTE", 1)
                .containsEntry("CERTIFICACION", 2);
    }

    @Test
    @DisplayName("Si un observador falla, los demas siguen procesando el evento")
    void unObservadorQueFallaNoDetieneLaCadena() {
        ObservadorLote defectuoso = new ObservadorLote() {
            @Override
            public void actualizar(final EventoLote evento) {
                throw new IllegalStateException("fallo simulado");
            }

            @Override
            public String getNombre() {
                return "ObservadorDefectuoso";
            }
        };
        List<String> recibidos = new ArrayList<>();
        ObservadorLote espia = new ObservadorLote() {
            @Override
            public void actualizar(final EventoLote evento) {
                recibidos.add(evento.codigoLote());
            }

            @Override
            public String getNombre() {
                return "ObservadorEspia";
            }
        };
        PublicadorEventosLote publicador = new PublicadorEventosLote(List.of(defectuoso, espia));

        publicador.publicar(EventoLote.de(TipoEvento.VERIFICACION, "LOT-9", 9L, "evento"));

        assertThat(recibidos).containsExactly("LOT-9");
        assertThat(publicador.nombresObservadores()).contains("ObservadorDefectuoso", "ObservadorEspia");
    }

    @Test
    @DisplayName("El observador de notificaciones conserva el aviso mas reciente primero")
    void avisosEnOrdenDescendente() {
        notificacion.actualizar(EventoLote.de(TipoEvento.REGISTRO_LOTE, "L-A", 1L, "primero"));
        notificacion.actualizar(EventoLote.de(TipoEvento.CERTIFICACION, "L-B", 2L, "segundo"));

        List<NotificacionResponse> avisos = notificacion.ultimosAvisos();

        assertThat(avisos).hasSize(2);
        assertThat(avisos.get(0).mensaje()).contains("L-B");
        assertThat(avisos.get(0).origen()).isEqualTo("ObservadorNotificacion");
    }
}
