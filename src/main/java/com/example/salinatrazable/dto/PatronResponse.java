package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * Descripcion de un patron de diseno aplicado en el proyecto.
 *
 * @param nombre nombre del patron
 * @param categoria categoria GoF del patron
 * @param problema problema que resuelve en SalinaTrazable
 * @param clases clases que participan en la implementacion
 */
@Schema(description = "Patron de diseno aplicado en el proyecto")
public record PatronResponse(String nombre, String categoria, String problema, List<String> clases) {
}
