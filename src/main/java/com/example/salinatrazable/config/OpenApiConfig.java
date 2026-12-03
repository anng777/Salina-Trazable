package com.example.salinatrazable.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuracion de la documentacion OpenAPI expuesta en Swagger UI.
 *
 * <p>La documentacion se genera a partir de las anotaciones de los controladores y DTOs, y
 * se completa con la informacion general del proyecto.</p>
 */
@Configuration
public class OpenApiConfig {

    /**
     * Define la metadata de la API.
     *
     * @return documento OpenAPI con titulo, version y etiquetas
     */
    @Bean
    public OpenAPI salinaTrazableOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SalinaTrazable API")
                        .version("1.0.0")
                        .description("ESTA PÁGINA ES LA DOCUMENTACIÓN TÉCNICA (Swagger). "
                                + "El panel para operar el sistema está en http://localhost:8080/ | "
                                + "Plataforma de trazabilidad de sal artesanal con sellos QR. "
                                + "Siete patrones de diseño: Singleton, Factory Method, Builder, "
                                + "Decorator, Facade, Strategy y Observer.")
                        .contact(new Contact().name("Proyecto SalinaTrazable")))
                .tags(List.of(
                        new Tag().name("Lotes").description("Registro, control de calidad y certificacion"),
                        new Tag().name("Sellos").description("Generacion y consulta de sellos QR"),
                        new Tag().name("Verificacion").description("Verificacion publica para el consumidor"),
                        new Tag().name("Pedidos").description("Cotizacion y atencion de pedidos de sellos"),
                        new Tag().name("Catalogo").description("Comunidades, indicadores y patrones")));
    }
}
