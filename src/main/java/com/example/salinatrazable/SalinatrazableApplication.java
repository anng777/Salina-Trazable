package com.example.salinatrazable;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del sistema SalinaTrazable.
 *
 * <p>SalinaTrazable es una plataforma de trazabilidad para la sal artesanal de las salineras
 * de Maras: registra comunidades, familias, pozas y lotes, genera un sello QR unico por
 * producto y permite que el consumidor verifique el origen y la autenticidad del producto.</p>
 *
 * <p>El proyecto aplica los patrones Singleton, Factory Method, Decorator y Strategy, y una
 * arquitectura por capas (controller - service - repository).</p>
 *
 * @author Proyecto SalinaTrazable
 * @version 1.0
 */
@SpringBootApplication
public class SalinatrazableApplication {

    /**
     * Punto de entrada de la aplicacion.
     *
     * @param args argumentos de linea de comandos
     */
    public static void main(final String[] args) {
        SpringApplication.run(SalinatrazableApplication.class, args);
    }
}
