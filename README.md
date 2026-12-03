# SalinaTrazable

Plataforma de trazabilidad para la sal artesanal de las salineras de Maras. Cada producto
lleva un **sello QR único** que el consumidor puede escanear para confirmar el origen, la
familia productora, el lote y el certificado gourmet del producto.

Proyecto final del curso **Diseño de Patrones**: aplicación completa en Spring Boot con
arquitectura por capas, principios SOLID, cuatro patrones de diseño, pruebas unitarias y
análisis de calidad de código.

## Tecnologías

| Elemento | Versión / herramienta |
|---|---|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.5.16 (Web, Data JPA, Validation) |
| Base de datos | H2 en memoria |
| Documentación de API | springdoc-openapi 2.10.1 (Swagger UI) |
| Pruebas | JUnit 5, AssertJ, Mockito, MockMvc |
| Cobertura | JaCoCo 0.8.12 |
| Calidad | PMD 7 y Checkstyle 10 (configuración en `config/`) |
| Build | Maven 3.9 |
| IDE | IntelliJ IDEA |

## Arquitectura

```
controller  ->  service (interfaces + impl)  ->  repository (Spring Data JPA)  ->  H2
      |                |
      v                v
     dto          patterns: singleton | factory | decorator | strategy
```

- **controller**: API REST documentada con OpenAPI.
- **service**: reglas de negocio; depende de interfaces (inversión de dependencias).
- **repository**: acceso a datos con Spring Data JPA.
- **domain**: 19 clases de dominio y 14 enumeraciones con relaciones JPA.
- **dto / mapper / exception**: contratos de la API, conversión y manejo global de errores.

## Patrones de diseño aplicados

| Patrón | Categoría | Dónde | Problema que resuelve |
|---|---|---|---|
| **Singleton** | Creacional | `patterns/singleton/GeneradorCodigos` | Centraliza la generación de códigos y tokens únicos (lotes, sellos, certificados, pedidos). |
| **Factory Method** | Creacional | `patterns/factory/*` | Crea sellos distintos (estándar, gourmet, granel) sin condicionales en el servicio. |
| **Builder** | Creacional | `patterns/builder/PedidoSelloBuilder` | Arma pedidos con datos obligatorios y opcionales, validando antes de persistir. |
| **Decorator** | Estructural | `patterns/decorator/*` | Agrega validación de certificado, alerta de reuso y auditoría a la verificación. |
| **Facade** | Estructural | `patterns/facade/TrazabilidadFacade` | Ejecuta lote, control, certificado, envasado y sello en una sola operación. |
| **Strategy** | Comportamiento | `patterns/strategy/*` | Calcula el precio según el segmento del cliente y el volumen del pedido. |
| **Observer** | Comportamiento | `patterns/observer/*` | Notifica auditoría, avisos e indicadores ante cada evento de lote. |

## Endpoints principales

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/api/lotes` | Registra un lote (valida poza activa y genera código con el Singleton) |
| GET | `/api/lotes` | Lista los lotes registrados |
| POST | `/api/lotes/{id}/controles` | Registra el control de calidad |
| POST | `/api/lotes/{id}/certificado` | Certifica el lote como gourmet |
| POST | `/api/lotes/{id}/productos` | Envasa el lote en un frasco o un saco |
| GET | `/api/productos` | Lista los productos envasados (con o sin sello) |
| POST | `/api/sellos` | Genera un sello QR con la fábrica |
| GET | `/api/sellos/{token}` | Consulta un sello |
| GET | `/api/sellos/{token}/qr` | Devuelve la imagen PNG del código QR |
| GET | `/api/verificacion/{token}` | Verificación pública (cadena de decoradores) |
| GET | `/verificar/{token}` | URL impresa en el QR |
| POST | `/api/pedidos/cotizar` | Cotiza aplicando la estrategia de precio |
| POST | `/api/pedidos` | Registra un pedido |
| PATCH | `/api/pedidos/{id}/atender` | Atiende el pedido y genera el despacho |
| POST | `/api/trazabilidad/lote-completo` | Proceso completo con el patrón Facade en una sola llamada |
| GET | `/api/comunidades` | Lista comunidades salineras |
| GET | `/api/resumen` | Indicadores del sistema |
| GET | `/api/patrones` | Los siete patrones aplicados y sus clases |
| GET | `/api/notificaciones` | Avisos generados por el patrón Observer |
| GET | `/api/metricas-eventos` | Conteo de eventos de lote por tipo |
| GET | `/api/auditoria` | Últimos eventos de auditoría |

## Ejecución

```bash
mvn spring-boot:run
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- Página de inicio: http://localhost:8080/ (redirige a Swagger UI)
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- Consola H2: http://localhost:8080/h2-console (JDBC `jdbc:h2:mem:salinatrazable`, usuario `sa`)

Cualquier ruta que no exista devuelve un JSON 404 con la lista de rutas válidas, no la página
"Whitelabel" de Spring.

**Si el puerto 8080 está ocupado** (por ejemplo, otro proyecto Spring Boot quedó corriendo),
la aplicación no arranca y Maven muestra `Port 8080 was already in use`. Tienes dos opciones:

1. Cerrar el otro proceso: en PowerShell, `Get-NetTCPConnection -LocalPort 8080` muestra el
   `OwningProcess`; luego `Stop-Process -Id <numero> -Force`.
2. Cambiar el puerto sin editar nada: `mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8090`
   (o ejecutar `ejecutar-8090.cmd`). En ese caso Swagger queda en http://localhost:8090/swagger-ui.html

Al arrancar se cargan datos de demostración: comunidad de Maras, dos familias, tres pozas,
dos lotes (uno certificado), tres productos, dos sellos, una verificación y un pedido atendido.

## Pruebas y calidad

```bash
mvn test                       # 37 pruebas
mvn verify                     # pruebas + reporte de cobertura JaCoCo
mvn pmd:pmd                    # reporte PMD en target/reports/pmd.html
mvn checkstyle:checkstyle      # reporte Checkstyle en target/reports/checkstyle.html
mvn javadoc:javadoc            # documentación en target/site/apidocs
```

Resultados de la última medición: 37 pruebas sin fallos, 71.6 % de líneas cubiertas,
0 hallazgos en PMD y 0 en Checkstyle.

## Estructura del repositorio

```
salinatrazable/
├── config/                  reglas de PMD y Checkstyle
├── docs/diagramas/          diagramas UML (.dot y .png)
├── src/main/java/...        código fuente
├── src/test/java/...        pruebas unitarias y de integración
└── pom.xml
```

## Autoría

Proyecto desarrollado para el curso de Diseño de Patrones. El código, los diagramas y la
documentación fueron elaborados por el integrante del equipo y se sustentan en la
bibliografía indicada en el informe.
