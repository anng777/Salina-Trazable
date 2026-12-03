package com.example.salinatrazable.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.example.salinatrazable.domain.enums.TipoCliente;

import com.example.salinatrazable.domain.enums.CanalVerificacion;

/**
 * Persona natural que compra sal artesanal para consumo.
 * Puede registrarse con DNI y tiene un canal de verificacion preferido.
 */
@Entity
@Table(name = "clientes_consumidor")
public class ConsumidorFinal extends Cliente {

    /** DNI del consumidor (opcional). */
    @Column(nullable = true, length = 8)
    private String dni;

    /** Canal de verificacion preferido. */
    @Column(nullable = false)
    private CanalVerificacion canalPreferido;

    /**
     * Constructor vacio requerido por JPA.
     */
    public ConsumidorFinal() {
    }

    /**
     * Registra un consumidor final.
     *
     * @param nombre nombre del consumidor
     * @param correo correo de contacto
     */
    public ConsumidorFinal(final String nombre, final String correo) {
        super(nombre, correo, TipoCliente.CONSUMIDOR_FINAL);
        this.canalPreferido = CanalVerificacion.WEB_MOVIL;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(final String dni) {
        this.dni = dni;
    }

    public CanalVerificacion getCanalPreferido() {
        return canalPreferido;
    }

    public void setCanalPreferido(final CanalVerificacion canalPreferido) {
        this.canalPreferido = canalPreferido;
    }

    @Override
    public String getResumenFiscal() {
        return dni == null ? "SIN DOCUMENTO" : "DNI " + dni;
    }

}
