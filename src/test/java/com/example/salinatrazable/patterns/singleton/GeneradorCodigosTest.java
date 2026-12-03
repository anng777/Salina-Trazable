package com.example.salinatrazable.patterns.singleton;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Pruebas del Singleton {@link GeneradorCodigos}.
 *
 * <p>Verifican la unicidad de la instancia, el formato de los codigos y que no existan
 * tokens repetidos incluso bajo acceso concurrente.</p>
 */
class GeneradorCodigosTest {

    /** Instancia bajo prueba. */
    private GeneradorCodigos generador;

    @BeforeEach
    void setUp() {
        generador = GeneradorCodigos.getInstancia();
        generador.reiniciarSecuencias();
    }

    @Test
    @DisplayName("getInstancia siempre devuelve el mismo objeto")
    void devuelveSiempreLaMismaInstancia() {
        GeneradorCodigos primera = GeneradorCodigos.getInstancia();
        GeneradorCodigos segunda = GeneradorCodigos.getInstancia();

        assertThat(primera).isSameAs(segunda);
        assertThat(primera).isSameAs(generador);
    }

    @Test
    @DisplayName("El codigo de lote sigue el formato LOT-COMUNIDAD-ANIO-SECUENCIA")
    void generaCodigoDeLoteConFormatoEsperado() {
        String codigo = generador.generarCodigoLote("Maras");

        assertThat(codigo).startsWith("LOT-MARAS-");
        assertThat(codigo).endsWith("0001");
    }

    @Test
    @DisplayName("Los tokens del QR son unicos y de 32 caracteres")
    void generaTokensUnicos() {
        Set<String> tokens = ConcurrentHashMap.newKeySet();
        for (int i = 0; i < 500; i++) {
            tokens.add(generador.generarToken());
        }

        assertThat(tokens).hasSize(500);
        assertThat(tokens).allSatisfy(token -> assertThat(token).hasSize(32));
    }

    @Test
    @DisplayName("La URL de verificacion contiene el token")
    void construyeUrlDeVerificacion() {
        String url = generador.generarUrlVerificacion("http://localhost:8080/", "ABC123");

        assertThat(url).isEqualTo("http://localhost:8080/verificar/ABC123");
    }

    @Test
    @DisplayName("No se repiten codigos de sello con acceso concurrente")
    void generaCodigosDeSelloUnicosEnConcurrencia() throws InterruptedException {
        int hilos = 8;
        int porHilo = 100;
        Set<String> codigos = ConcurrentHashMap.newKeySet();
        CountDownLatch inicio = new CountDownLatch(1);
        CountDownLatch fin = new CountDownLatch(hilos);
        ExecutorService ejecutor = Executors.newFixedThreadPool(hilos);

        for (int i = 0; i < hilos; i++) {
            ejecutor.submit(() -> {
                try {
                    inicio.await();
                    for (int j = 0; j < porHilo; j++) {
                        codigos.add(GeneradorCodigos.getInstancia().generarCodigoSello("EST"));
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    fin.countDown();
                }
            });
        }
        inicio.countDown();
        assertThat(fin.await(10, TimeUnit.SECONDS)).isTrue();
        ejecutor.shutdown();

        assertThat(codigos).hasSize(hilos * porHilo);
    }
}
