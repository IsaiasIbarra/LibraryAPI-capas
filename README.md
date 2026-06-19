# Documentación del proyecto: Library Mgt Capas

## Resumen

Aplicación Java Spring Boot con arquitectura en capas para la gestión de una biblioteca (autores, libros, préstamos). Proyecto configurado para Java 17 y Spring Boot.

## Dependencias principales

Las dependencias están en [pom.xml](pom.xml). Las librerías más relevantes:

- **Spring Boot Parent**: gestión de dependencias y versión (Spring Boot 3.5.15).
- **spring-boot-starter-data-jpa**: integración con JPA y repositorios.
- **spring-boot-starter-web**: creación de controladores REST y servidor embebido.
- **springdoc-openapi-starter-webmvc-ui (v2.8.16)**: generación de documentación OpenAPI / Swagger UI.
- **mssql-jdbc** (runtime): driver JDBC para Microsoft SQL Server.
- **lombok** (opcional): reducción de código repetitivo (getters/setters, constructors).
- **mapstruct & mapstruct-processor** (v1.6.3): generación de mappers entre entidades y DTOs.
- **spring-boot-starter-test** (scope test): utilidades para pruebas unitarias/integración.

## Propiedades y build

- Java: `17` (ver property `java.version` en [pom.xml](pom.xml)).
- MapStruct version: `${org.mapstruct.version}` = 1.6.3.
- Plugins: `spring-boot-maven-plugin`, `maven-compiler-plugin` (configura procesadores de anotaciones: Lombok y MapStruct).

## Arquitectura en capas (visión general)

La aplicación sigue una arquitectura típica en capas:

- **Expose / Controller**: puntos de entrada REST. Interfaces en `src/main/java/com/Isaias/library_mgt_capas/application/expose/controller` y sus implementaciones en `impl`.
- **Service**: lógica de negocio ubicada en `application/service` y su implementación en `application/service/impl`.
- **Mapper / DTO**: conversión entre entidades y objetos de transferencia (DTO). Mappers en `application/mapper` y DTOs en `application/dto` (subcarpetas `autores`, `libros`, `prestamos`). MapStruct genera las implementaciones en `target/generated-sources/annotations/...`.
- **Persistence**: entidades JPA en `persistence/entity` y repositorios Spring Data en `persistence/repository`.
- **Shared**: utilidades, constantes y manejo de excepciones en `shared` (por ejemplo `exception`, `constant`).

Diagrama conceptual (capas, de arriba abajo):

- Controllers (Expose)
- Services (Business)
- Repositories (Persistence)
- Database

## Estructura de directorios clave

- [src/main/java/com/Isaias/library_mgt_capas/LibraryMgtCapasApplication.java](src/main/java/com/Isaias/library_mgt_capas/LibraryMgtCapasApplication.java) - clase principal Spring Boot.
- [src/main/resources/application.properties](src/main/resources/application.properties) - configuración (datasource, puerto, etc.).
- `application/dto/` - DTOs para `autores`, `libros`, `prestamos`.
- `application/mapper/` - interfaces MapStruct: `AutorMapper`, `LibroMapper`, `PrestamoMapper` (implementaciones generadas en `target`).
- `application/service/` y `application/service/impl/` - interfaces y clases de servicio.
- `expose/controller/` y `expose/controller/impl/` - controladores REST.
- `persistence/entity/` - entidades JPA (`Autor.java`, `Libro.java`, `Prestamo.java`).
- `persistence/repository/` - repositorios Spring Data (`AutorRepository`, `LibroRepository`, `PrestamoRepository`).
- `shared/` - constantes y manejo global de excepciones (`GlobalExceptionHandler`, `ResourceNotFoundException`, `ConflictException`).

## Flujo típico de una petición

1. El cliente hace una petición HTTP al endpoint expuesto por un controlador en `expose/controller/impl`.
2. El controlador valida/transforma la petición (usa DTOs) y llama al `Service` correspondiente.
3. El `Service` contiene la lógica de negocio y usa los `Repository` para persistencia.
4. Entidades JPA son convertidas a DTOs vía `Mapper` (MapStruct) y devueltas al controlador.
5. El controlador responde al cliente (JSON), o lanza excepciones que maneja `GlobalExceptionHandler`.

## Cómo ejecutar y compilar

En Linux/Mac:

```bash
./mvnw clean package
./mvnw spring-boot:run
```

En Windows (cmd/powershell):

```powershell
mvnw.cmd clean package
mvnw.cmd spring-boot:run
```

Ejecutar tests:

```bash
./mvnw test
```

Notas:

- Asegúrate de configurar la conexión a la base de datos en [src/main/resources/application.properties](src/main/resources/application.properties) antes de ejecutar (datasource URL, usuario, contraseña) si usas MS SQL Server.
- Si prefieres una base en memoria para pruebas locales, ajustar `spring.datasource.*` a H2 (añadir dependencia H2 si se usa).

## Documentación de la API

Se provee OpenAPI/Swagger UI mediante `springdoc-openapi`. Al arrancar la aplicación se puede acceder normalmente en `http://localhost:8080/swagger-ui.html` o en la ruta que configure `springdoc`.

## Notas sobre herramientas y convenciones

- MapStruct: las interfaces de mapper están anotadas para generar las implementaciones; las clases generadas aparecen en `target/generated-sources/annotations`.
- Lombok: utilizado para reducir boilerplate; si el IDE no reconoce las anotaciones, activar el plugin de Lombok y habilitar el procesamiento de anotaciones.
- Manejo de excepciones centralizado en `shared/exception/GlobalExceptionHandler.java`.

## Archivos relevantes

- [pom.xml](pom.xml)
- [src/main/java/com/Isaias/library_mgt_capas/LibraryMgtCapasApplication.java](src/main/java/com/Isaias/library_mgt_capas/LibraryMgtCapasApplication.java)
- [src/main/resources/application.properties](src/main/resources/application.properties)

## Siguientes pasos sugeridos

- Verificar `application.properties` y configurar la DB para pruebas locales.
- Ejecutar `./mvnw test` para validar el suite de pruebas.
- Si desea, puedo generar un `README.md` resumido en inglés o añadir ejemplos de endpoints comunes.

---

Generado automáticamente: documentación inicial del proyecto.

## Ejemplos de endpoints y payloads

Base URL: `/api/v1/`

Autores

- Listar autores
  - Endpoint: `GET /api/v1/autores`
  - Response (200):

```json
[
  {
    "id": 1,
    "nombre": "Gabriel García Márquez",
    "nacionalidad": "Colombia"
  }
]
```

- Obtener autor por ID
  - Endpoint: `GET /api/v1/autor/{id}`
  - Response (200):

```json
{
  "id": 1,
  "nombre": "Gabriel García Márquez",
  "nacionalidad": "Colombia",
  "libros": [{ "id": 10, "titulo": "Cien años de soledad" }]
}
```

- Crear autor
  - Endpoint: `POST /api/v1/autor`
  - Request body:

```json
{
  "nombre": "Mario Vargas Llosa",
  "nacionalidad": "Perú"
}
```

    - Response (201):

```json
{
  "id": 2,
  "nombre": "Mario Vargas Llosa",
  "nacionalidad": "Perú"
}
```

Libros

- Listar libros
  - Endpoint: `GET /api/v1/libros`
  - Response (200):

```json
[
  {
    "id": 10,
    "titulo": "Cien años de soledad",
    "isbn": "978-...",
    "autorId": 1
  }
]
```

- Obtener libro por ID
  - Endpoint: `GET /api/v1/libro/{id}`
  - Response (200):

```json
{
  "id": 10,
  "titulo": "Cien años de soledad",
  "isbn": "978-...",
  "autor": { "id": 1, "nombre": "Gabriel García Márquez" }
}
```

- Crear libro
  - Endpoint: `POST /api/v1/libro`
  - Request body:

```json
{
  "titulo": "La ciudad y los perros",
  "isbn": "978-61-250-2072-7",
  "autorId": 2
}
```

    - Response (201):

```json
{
  "id": 11,
  "titulo": "La ciudad y los perros",
  "isbn": "978-61-250-2072-7",
  "autorId": 2
}
```

Préstamos

- Listar préstamos
  - Endpoint: `GET /api/v1/prestamos`
  - Response (200):

```json
[
  {
    "id": 100,
    "fechaInicio": "2026-06-09T00:00:00Z",
    "socioNombre": "Juan Lopez",
    "libroId": 11
  }
]
```

- Obtener préstamo por ID
  - Endpoint: `GET /api/v1/prestamo/{id}`
  - Response (200):

```json
{
  "id": 100,
  "fechaInicio": "2026-06-09T00:00:00Z",
  "socioNombre": "Juan Lopez",
  "libroId": 11
}
```

- Crear préstamo
  - Endpoint: `POST /api/v1/prestamo`
  - Request body:

```json
{
  "socioNombre": "Juan Lopez",
  "fechaInicio": "2026-06-09T00:00:00Z",
  "libroId": 11
}
```

    - Response (201):

```json
{
  "id": 101,
  "fechaInicio": "2026-06-09T00:00:00Z",
  "socioNombre": "Juan Lopez",
  "libroId": 11
}
```

Ejemplos `curl`

```bash
# Crear autor
curl -X POST http://localhost:8080/api/v1/autor \
	-H "Content-Type: application/json" \
	-d '{"nombre":"Mario Vargas Llosa","nacionalidad":"Perú"}'

# Crear libro
curl -X POST http://localhost:8080/api/v1/libro \
	-H "Content-Type: application/json" \
	-d '{"titulo":"La ciudad y los perros","isbn":"978-61-250-2072-7","autorId":2}'

# Crear préstamo
curl -X POST http://localhost:8080/api/v1/prestamo \
	-H "Content-Type: application/json" \
	-d '{"socioNombre":"Juan Lopez","fechaInicio":"2026-06-09T00:00:00Z","libroId":11}'
```
