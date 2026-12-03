package com.example.salinatrazable.patterns.singleton;

import java.text.Normalizer;
import java.time.LocalDate;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Generador centralizado de codigos y tokens del sistema (patron <b>Singleton</b>).
 *
 * <p><b>Problema:</b> los codigos de lote, sello, certificado y los tokens de los QR se
 * generan en distintos servicios. Si cada servicio tuviera su propio contador, dos lotes
 * podrian recibir el mismo codigo y el sello QR dejaria de ser un identificador unico,
 * rompiendo la trazabilidad.</p>
 *
 * <p><b>Solucion:</b> una unica instancia compartida en toda la JVM que centraliza la
 * generacion con contadores atomicos. Se usa el idioma <i>initialization-on-demand
 * holder</i>, que garantiza carga perezosa y seguridad entre hilos sin sincronizacion
 * explicita.</p>
 *
 * <p><b>Por que Singleton y no una clase de utilidades estatica:</b> el generador tiene
 * estado (los contadores) y se inyecta como colaborador, lo que permite controlarlo en las
 * pruebas y respetar el principio de responsabilidad unica.</p>
 *
 * @author Proyecto SalinaTrazable
 * @version 1.0
 */
public final class GeneradorCodigos {

    /** Prefijo de los codigos de lote. */
    private static final String PREFIJO_LOTE = "LOT";

    /** Prefijo de los codigos de producto. */
    private static final String PREFIJO_PRODUCTO = "PRD";

    /** Prefijo de los codigos de sello. */
    private static final String PREFIJO_SELLO = "SEL";

    /** Prefijo de los numeros de certificado. */
    private static final String PREFIJO_CERTIFICADO = "CERT";

    /** Prefijo de los numeros de pedido. */
    private static final String PREFIJO_PEDIDO = "PED";

    /** Prefijo de las guias de despacho. */
    private static final String PREFIJO_GUIA = "GUI";

    /** Contador de lotes generados. */
    private final AtomicInteger secuenciaLotes = new AtomicInteger(0);

    /** Contador de productos generados. */
    private final AtomicInteger secuenciaProductos = new AtomicInteger(0);

    /** Contador de sellos generados. */
    private final AtomicInteger secuenciaSellos = new AtomicInteger(0);

    /** Contador de certificados generados. */
    private final AtomicInteger secuenciaCertificados = new AtomicInteger(0);

    /** Contador de pedidos generados. */
    private final AtomicInteger secuenciaPedidos = new AtomicInteger(0);

    /** Contador de guias de despacho generadas. */
    private final AtomicInteger secuenciaGuias = new AtomicInteger(0);

    /**
     * Constructor privado: impide crear instancias desde fuera de la clase.
     */
    private GeneradorCodigos() {
        // Intencionalmente vacio: el Singleton controla su propia creacion.
    }

    /**
     * Devuelve la unica instancia del generador.
     *
     * @return instancia compartida del generador de codigos
     */
    public static GeneradorCodigos getInstancia() {
        return Holder.INSTANCIA;
    }

    /**
     * Genera un codigo unico de lote.
     *
     * @param codigoComunidad codigo o nombre corto de la comunidad salinera
     * @return codigo con formato LOT-COMUNIDAD-ANIO-SECUENCIA
     */
    public String generarCodigoLote(final String codigoComunidad) {
        return String.format("%s-%s-%d-%04d", PREFIJO_LOTE, normalizar(codigoComunidad),
                LocalDate.now().getYear(), secuenciaLotes.incrementAndGet());
    }

    /**
     * Genera un codigo unico de producto envasado.
     *
     * @param codigoLote codigo del lote al que pertenece el producto
     * @return codigo con formato PRD-LOTE-SECUENCIA
     */
    public String generarCodigoProducto(final String codigoLote) {
        return String.format("%s-%s-%04d", PREFIJO_PRODUCTO, normalizar(codigoLote),
                secuenciaProductos.incrementAndGet());
    }

    /**
     * Genera un codigo legible de sello de seguridad.
     *
     * @param prefijo prefijo del tipo de sello (EST, GOU o GRA)
     * @return codigo con formato SEL-PREFIJO-ANIO-SECUENCIA
     */
    public String generarCodigoSello(final String prefijo) {
        return String.format("%s-%s-%d-%05d", PREFIJO_SELLO, normalizar(prefijo),
                LocalDate.now().getYear(), secuenciaSellos.incrementAndGet());
    }

    /**
     * Genera un token unico e irrepetible para el QR.
     *
     * @return cadena hexadecimal de 32 caracteres en mayusculas
     */
    public String generarToken() {
        return UUID.randomUUID().toString().replace("-", "").toUpperCase(Locale.ROOT);
    }

    /**
     * Construye la URL publica de verificacion de un token.
     *
     * @param urlBase URL base del servicio de verificacion
     * @param token token del sello
     * @return URL completa de verificacion
     */
    public String generarUrlVerificacion(final String urlBase, final String token) {
        String base = (urlBase == null || urlBase.isBlank()) ? "http://localhost:8080" : urlBase;
        String limpia = base.endsWith("/") ? base.substring(0, base.length() - 1) : base;
        return limpia + "/verificar/" + token;
    }

    /**
     * Genera un numero unico de certificado gourmet.
     *
     * @return numero con formato CERT-ANIO-SECUENCIA
     */
    public String generarNumeroCertificado() {
        return String.format("%s-%d-%04d", PREFIJO_CERTIFICADO, LocalDate.now().getYear(),
                secuenciaCertificados.incrementAndGet());
    }

    /**
     * Genera un numero unico de pedido de sellos.
     *
     * @return numero con formato PED-ANIO-SECUENCIA
     */
    public String generarNumeroPedido() {
        return String.format("%s-%d-%04d", PREFIJO_PEDIDO, LocalDate.now().getYear(),
                secuenciaPedidos.incrementAndGet());
    }

    /**
     * Genera un numero unico de guia de despacho.
     *
     * @return numero con formato GUI-ANIO-SECUENCIA
     */
    public String generarNumeroGuia() {
        return String.format("%s-%d-%04d", PREFIJO_GUIA, LocalDate.now().getYear(),
                secuenciaGuias.incrementAndGet());
    }

    /**
     * Cantidad de sellos generados desde el arranque (util para la demostracion).
     *
     * @return secuencia actual de sellos
     */
    public int getSecuenciaSellos() {
        return secuenciaSellos.get();
    }

    /**
     * Reinicia los contadores. Solo se usa en pruebas automatizadas.
     */
    void reiniciarSecuencias() {
        secuenciaLotes.set(0);
        secuenciaProductos.set(0);
        secuenciaSellos.set(0);
        secuenciaCertificados.set(0);
        secuenciaPedidos.set(0);
        secuenciaGuias.set(0);
    }

    /**
     * Quita acentos, espacios y simbolos de un texto para usarlo dentro de un codigo.
     *
     * @param texto texto original
     * @return texto normalizado en mayusculas
     */
    private String normalizar(final String texto) {
        if (texto == null || texto.isBlank()) {
            return "SIN";
        }
        String sinAcentos = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return sinAcentos.replaceAll("[^A-Za-z0-9]", "").toUpperCase(Locale.ROOT);
    }

    /**
     * Holder del Singleton: la instancia se crea en la primera invocacion.
     */
    private static final class Holder {
        /** Instancia unica del generador. */
        private static final GeneradorCodigos INSTANCIA = new GeneradorCodigos();

        private Holder() {
        }
    }
}
