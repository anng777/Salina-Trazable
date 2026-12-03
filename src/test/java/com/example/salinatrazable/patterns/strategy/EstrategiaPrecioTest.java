package com.example.salinatrazable.patterns.strategy;

import com.example.salinatrazable.domain.enums.TipoCliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Pruebas del patron Strategy: descuentos por segmento y por volumen.
 */
class EstrategiaPrecioTest {

    /** Precio de lista del sello gourmet. */
    private static final BigDecimal PRECIO_GOURMET = new BigDecimal("1.50");

    /** Contexto con las tres estrategias. */
    private CalculadoraPrecios calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraPrecios(List.of(new PrecioConsumidorFinal(),
                new PrecioDistribuidor(), new PrecioGastronomico()));
    }

    @Test
    @DisplayName("El consumidor final paga el precio de lista en compras pequenas")
    void consumidorFinalSinDescuento() {
        BigDecimal unitario = calculadora.calcularPrecioUnitario(TipoCliente.CONSUMIDOR_FINAL,
                PRECIO_GOURMET, 6);
        BigDecimal descuento = calculadora.obtener(TipoCliente.CONSUMIDOR_FINAL)
                .getDescuentoPorcentaje(6);

        assertThat(unitario).isEqualByComparingTo("1.50");
        assertThat(descuento).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("El consumidor final recibe 5% desde 12 unidades")
    void consumidorFinalPorDocena() {
        BigDecimal unitario = calculadora.calcularPrecioUnitario(TipoCliente.CONSUMIDOR_FINAL,
                PRECIO_GOURMET, 12);

        assertThat(unitario).isEqualByComparingTo("1.43");
    }

    @Test
    @DisplayName("El distribuidor recibe 15% y 20% desde 100 unidades")
    void distribuidorPorVolumen() {
        BigDecimal conQuince = calculadora.calcularPrecioUnitario(TipoCliente.DISTRIBUIDOR,
                PRECIO_GOURMET, 50);
        BigDecimal conVeinte = calculadora.calcularPrecioUnitario(TipoCliente.DISTRIBUIDOR,
                PRECIO_GOURMET, 100);

        assertThat(conQuince).isEqualByComparingTo("1.28");
        assertThat(conVeinte).isEqualByComparingTo("1.20");
    }

    @Test
    @DisplayName("El cliente gastronomico recibe 10% y 18% desde 50 unidades")
    void gastronomicoPorVolumen() {
        BigDecimal base = calculadora.calcularPrecioUnitario(TipoCliente.GASTRONOMICO, PRECIO_GOURMET, 10);
        BigDecimal volumen = calculadora.calcularPrecioUnitario(TipoCliente.GASTRONOMICO,
                PRECIO_GOURMET, 50);

        assertThat(base).isEqualByComparingTo("1.35");
        assertThat(volumen).isEqualByComparingTo("1.23");
    }

    @Test
    @DisplayName("Cada estrategia se identifica con su segmento")
    void cadaEstrategiaConoceSuSegmento() {
        assertThat(calculadora.obtener(TipoCliente.DISTRIBUIDOR)).isInstanceOf(PrecioDistribuidor.class);
        assertThat(calculadora.obtener(TipoCliente.GASTRONOMICO)).isInstanceOf(PrecioGastronomico.class);
        assertThat(calculadora.obtener(TipoCliente.CONSUMIDOR_FINAL)).isInstanceOf(PrecioConsumidorFinal.class);
        assertThat(calculadora.nombres()).hasSize(3);
    }
}
