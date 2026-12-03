package com.example.salinatrazable.patterns.builder;

import com.example.salinatrazable.domain.ConsumidorFinal;
import com.example.salinatrazable.domain.PedidoSello;
import com.example.salinatrazable.domain.enums.EstadoPedido;
import com.example.salinatrazable.domain.enums.TipoSello;
import com.example.salinatrazable.exception.ReglaNegocioException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Pruebas del patron Builder sobre la construccion de pedidos.
 */
class PedidoSelloBuilderTest {

    /** Cliente de prueba. */
    private final ConsumidorFinal cliente = new ConsumidorFinal("Ana Torres", "ana@correo.pe");

    @Test
    @DisplayName("Construye un pedido con cliente, observacion y dos lineas")
    void construyePedidoCompleto() {
        PedidoSello pedido = new PedidoSelloBuilder("PED-2026-0001", LocalDate.now())
                .conCliente(cliente)
                .conObservacion("Entrega en agencia")
                .conLinea(TipoSello.GOURMET, 10, new BigDecimal("1.50"))
                .conLinea(TipoSello.GRANEL, 5, new BigDecimal("0.45"))
                .construir();

        assertThat(pedido.getCliente()).isSameAs(cliente);
        assertThat(pedido.getObservacion()).isEqualTo("Entrega en agencia");
        assertThat(pedido.getDetalles()).hasSize(2);
        assertThat(pedido.getTotal()).isEqualByComparingTo("17.25");
        assertThat(pedido.getEstado()).isEqualTo(EstadoPedido.SOLICITADO);
    }

    @Test
    @DisplayName("No construye un pedido sin cliente")
    void exigeCliente() {
        PedidoSelloBuilder builder = new PedidoSelloBuilder("PED-2026-0002", LocalDate.now())
                .conLinea(TipoSello.ESTANDAR, 5, new BigDecimal("0.80"));

        assertThatThrownBy(builder::construir)
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("cliente");
    }

    @Test
    @DisplayName("No construye un pedido sin lineas")
    void exigeAlMenosUnaLinea() {
        PedidoSelloBuilder builder = new PedidoSelloBuilder("PED-2026-0003", LocalDate.now())
                .conCliente(cliente);

        assertThatThrownBy(builder::construir)
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("linea");
    }
}
