package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

import com.example.salinatrazable.domain.enums.TipoCliente;

/**
 * Datos para registrar un pedido de sellos.
 *
 * @param nombreCliente nombre o razon social del cliente
 * @param correoCliente correo del cliente
 * @param tipoCliente segmento comercial
 * @param documento RUC del distribuidor (opcional)
 * @param observacion observacion del pedido
 * @param items lineas del pedido
 */
@Schema(description = "Datos para registrar un pedido de sellos")
public record CrearPedidoRequest(
        @NotBlank(message = "El nombre del cliente es obligatorio") String nombreCliente,
        @NotBlank @Email(message = "El correo no es valido") String correoCliente,
        @NotNull(message = "El tipo de cliente es obligatorio") TipoCliente tipoCliente,
        @Size(max = 11, message = "El documento no debe superar 11 caracteres") String documento,
        String observacion,
        @NotEmpty(message = "El pedido debe tener al menos una linea")
        List<@Valid ItemPedidoRequest> items) {
}
