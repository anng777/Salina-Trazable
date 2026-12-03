package com.example.salinatrazable.dto;

import com.example.salinatrazable.domain.enums.ResultadoVerificacion;

import java.util.ArrayList;
import java.util.List;

/**
 * Resultado de la verificacion de un sello QR.
 *
 * <p>Es un objeto mutable a proposito: cada decorador de la cadena de verificacion agrega
 * informacion (certificado, alerta de reuso, auditoria) sobre el mismo resultado antes de
 * devolverlo al consumidor.</p>
 */
public class ResultadoVerificacionDTO {

    /** Resultado global de la verificacion. */
    private ResultadoVerificacion resultado;

    /** Mensaje explicativo para el consumidor. */
    private String mensaje;

    /** Codigo legible del sello. */
    private String codigoSello;

    /** Token consultado. */
    private String token;

    /** Identificador interno del lote (para consultas de certificado). */
    private Long idLote;

    /** Codigo del lote asociado. */
    private String codigoLote;

    /** Variedad de sal del lote. */
    private String tipoSal;

    /** Familia salinera productora. */
    private String familia;

    /** Comunidad salinera de origen. */
    private String comunidad;

    /** Cantidad de escaneos registrados para el sello. */
    private int escaneos;

    /** Indica si el lote cuenta con certificado gourmet vigente. */
    private boolean certificadoVigente;

    /** Numero del certificado gourmet, si existe. */
    private String numeroCertificado;

    /** Validaciones aplicadas por los decoradores. */
    private List<String> validaciones = new ArrayList<>();

    /**
     * Crea un resultado con su estado y mensaje.
     *
     * @param resultado estado de la verificacion
     * @param mensaje mensaje para el consumidor
     */
    public ResultadoVerificacionDTO(final ResultadoVerificacion resultado, final String mensaje) {
        this.resultado = resultado;
        this.mensaje = mensaje;
    }

    /**
     * Agrega una validacion aplicada por un decorador.
     *
     * @param validacion nombre de la validacion
     */
    public void agregarValidacion(final String validacion) {
        this.validaciones.add(validacion);
    }

    public ResultadoVerificacion getResultado() {
        return resultado;
    }

    public void setResultado(final ResultadoVerificacion resultado) {
        this.resultado = resultado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(final String mensaje) {
        this.mensaje = mensaje;
    }

    public String getCodigoSello() {
        return codigoSello;
    }

    public void setCodigoSello(final String codigoSello) {
        this.codigoSello = codigoSello;
    }

    public String getToken() {
        return token;
    }

    public void setToken(final String token) {
        this.token = token;
    }

    public Long getIdLote() {
        return idLote;
    }

    public void setIdLote(final Long idLote) {
        this.idLote = idLote;
    }

    public String getCodigoLote() {
        return codigoLote;
    }

    public void setCodigoLote(final String codigoLote) {
        this.codigoLote = codigoLote;
    }

    public String getTipoSal() {
        return tipoSal;
    }

    public void setTipoSal(final String tipoSal) {
        this.tipoSal = tipoSal;
    }

    public String getFamilia() {
        return familia;
    }

    public void setFamilia(final String familia) {
        this.familia = familia;
    }

    public String getComunidad() {
        return comunidad;
    }

    public void setComunidad(final String comunidad) {
        this.comunidad = comunidad;
    }

    public int getEscaneos() {
        return escaneos;
    }

    public void setEscaneos(final int escaneos) {
        this.escaneos = escaneos;
    }

    public boolean isCertificadoVigente() {
        return certificadoVigente;
    }

    public void setCertificadoVigente(final boolean certificadoVigente) {
        this.certificadoVigente = certificadoVigente;
    }

    public String getNumeroCertificado() {
        return numeroCertificado;
    }

    public void setNumeroCertificado(final String numeroCertificado) {
        this.numeroCertificado = numeroCertificado;
    }

    public List<String> getValidaciones() {
        return validaciones;
    }

    public void setValidaciones(final List<String> validaciones) {
        this.validaciones = validaciones;
    }
}
