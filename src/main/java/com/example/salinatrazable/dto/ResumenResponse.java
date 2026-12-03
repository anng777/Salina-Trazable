package com.example.salinatrazable.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import java.util.Map;

/**
 * Resumen de indicadores del sistema, usado en el panel de control.
 *
 * @param comunidades cantidad de comunidades registradas
 * @param familias cantidad de familias salineras
 * @param pozas cantidad de pozas
 * @param lotes cantidad de lotes
 * @param productos cantidad de productos envasados
 * @param sellos cantidad de sellos emitidos
 * @param verificaciones cantidad de verificaciones de consumidores
 * @param pedidos cantidad de pedidos de sellos
 * @param lotesPorEstado cantidad de lotes agrupados por estado
 * @param patrones patrones de diseno aplicados
 */
@Schema(description = "Indicadores generales del sistema")
public record ResumenResponse(long comunidades, long familias, long pozas, long lotes, long productos,
                              long sellos, long verificaciones, long pedidos,
                              Map<String, Long> lotesPorEstado, List<String> patrones) {
}
