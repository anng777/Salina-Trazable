package com.example.salinatrazable.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.salinatrazable.domain.enums.TipoCliente;

/**
 * Cliente que solicita sellos o compra sal artesanal.
 * Es abstracta: un cliente puede ser distribuidor, gastronomico o consumidor final.
 */
@Entity
@Table(name = "clientes")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo_cliente_entidad", discriminatorType = DiscriminatorType.STRING)
public abstract class Cliente {

    /** Identificador generado por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre o razon social del cliente. */
    @Column(nullable = false, length = 120)
    private String nombre;

    /** Correo electronico de contacto. */
    @Column(nullable = false, length = 120)
    private String correo;

    /** Telefono de contacto (opcional). */
    @Column(nullable = true, length = 20)
    private String telefono;

    /** Fecha de alta del cliente. */
    @Column(nullable = false)
    private LocalDate fechaRegistro;

    /** Segmento comercial del cliente. */
    @Column(nullable = false)
    private TipoCliente tipoCliente;

    /** Pedidos de sellos realizados por el cliente. */
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PedidoSello> pedidos = new ArrayList<>();

    /**
     * Constructor vacio requerido por JPA.
     */
    public Cliente() {
    }

    /**
     * Registra un cliente.
     *
     * @param nombre nombre o razon social
     * @param correo correo de contacto
     * @param tipoCliente segmento comercial
     */
    public Cliente(final String nombre, final String correo, final TipoCliente tipoCliente) {
        this.nombre = nombre;
        this.correo = correo;
        this.tipoCliente = tipoCliente;
        this.fechaRegistro = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(final String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(final String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(final LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(final TipoCliente tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public List<PedidoSello> getPedidos() {
        return pedidos;
    }

    public void setPedidos(final List<PedidoSello> pedidos) {
        this.pedidos = pedidos;
    }

    public abstract String getResumenFiscal();

}
