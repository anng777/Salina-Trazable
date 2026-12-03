package com.example.salinatrazable;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.salinatrazable.dto.CrearLoteRequest;
import com.example.salinatrazable.domain.enums.TipoSal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Pruebas de integracion de la API REST.
 *
 * <p>Levanta el contexto completo de Spring con la base H2 en memoria y los datos de
 * demostracion, y recorre los endpoints principales del sistema.</p>
 */
@SpringBootTest
@AutoConfigureMockMvc
class SalinatrazableApplicationTests {

    /** Cliente HTTP de pruebas. */
    @Autowired
    private MockMvc mockMvc;

    /** Serializador de objetos de prueba. */
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("El contexto de Spring carga y expone los indicadores")
    void exponeResumenDelSistema() throws Exception {
        mockMvc.perform(get("/api/resumen"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.comunidades").value(1))
                .andExpect(jsonPath("$.lotes").isNumber())
                .andExpect(jsonPath("$.patrones.length()").value(7));
    }

    @Test
    @DisplayName("El endpoint de patrones devuelve los siete patrones aplicados")
    void exponePatronesAplicados() throws Exception {
        mockMvc.perform(get("/api/patrones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(7))
                .andExpect(jsonPath("$[0].nombre").value("Singleton"))
                .andExpect(jsonPath("$[2].nombre").value("Decorator"))
                .andExpect(jsonPath("$[3].nombre").value("Strategy"))
                .andExpect(jsonPath("$[4].nombre").value("Builder"))
                .andExpect(jsonPath("$[5].nombre").value("Facade"))
                .andExpect(jsonPath("$[6].nombre").value("Observer"));
    }

    @Test
    @DisplayName("El proceso completo de trazabilidad responde 201 en una sola llamada")
    void ejecutaProcesoCompleto() throws Exception {
        String cuerpo = """
                {"pozaId":1,"fechaProduccion":"2026-11-01","cantidadKg":90.00,
                 "tipoSal":"MARINA","humedadPorcentaje":1.20,"impurezasPorcentaje":0.30,
                 "nivel":"A","entidadCertificadora":"INDECOPI","fechaVencimiento":"2027-12-31",
                 "puntaje":95.0,"pesoGramos":250}
                """;

        mockMvc.perform(post("/api/trazabilidad/lote-completo")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(cuerpo))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.codigoLote").exists())
                .andExpect(jsonPath("$.codigoSello").exists())
                .andExpect(jsonPath("$.token").exists());
    }

    @Test
    @DisplayName("Registra un lote por la API y responde 201")
    void registraLotePorApi() throws Exception {
        CrearLoteRequest request = new CrearLoteRequest(1L, LocalDate.now(), new BigDecimal("75.50"),
                TipoSal.MARINA, "Lote creado desde la prueba de integracion");

        mockMvc.perform(post("/api/lotes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.codigoLote").exists())
                .andExpect(jsonPath("$.estado").value("REGISTRADO"));
    }

    @Test
    @DisplayName("Rechaza un lote con datos invalidos y responde 400")
    void validaDatosDelLote() throws Exception {
        mockMvc.perform(post("/api/lotes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cantidadKg\":0}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errores").exists());
    }

    @Test
    @DisplayName("Un token desconocido devuelve NO_ENCONTRADO")
    void verificaTokenDesconocido() throws Exception {
        mockMvc.perform(get("/api/verificacion/TOKEN-QUE-NO-EXISTE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resultado").value("NO_ENCONTRADO"))
                .andExpect(jsonPath("$.validaciones").isArray());
    }

    @Test
    @DisplayName("La documentacion OpenAPI se genera correctamente")
    void exponeDocumentacionOpenApi() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("SalinaTrazable API"))
                .andExpect(jsonPath("$.paths['/api/lotes']").exists());
    }
}
