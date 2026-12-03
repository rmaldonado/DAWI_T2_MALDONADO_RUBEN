# Biblioteca API — Evaluación de Laboratorio T2 (DAWI)

API REST desarrollada con **Spring Boot**, **Spring Data JPA**, **MySQL** y **Swagger / OpenAPI 3** para la gestión CRUD de libros y reserva de ejemplares.

## Tecnologías

- Java 17
- Spring Boot (`spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`)
- MySQL (`mysql-connector-j`)
- Springdoc OpenAPI / Swagger UI
- JUnit 5 y MockMvc

## Configuración y ejecución

1. Crea o verifica la base de datos MySQL `bd_biblioteca` y las credenciales en `src/main/resources/application.properties`.
2. Ejecuta el proyecto:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Ejecuta las pruebas:
   ```bash
   ./mvnw test
   ```

## Swagger / OpenAPI

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

## Endpoints

### Libros (`/api/libros`)
- `POST /api/libros` — Registrar un libro (`201`, `400`, `409`, `500`)
- `GET /api/libros` — Listar todos los libros (`200`, `500`)
- `GET /api/libros/{id}` — Buscar libro por ID (`200`, `404`, `500`)
- `PUT /api/libros/{id}` — Actualizar un libro (`200`, `400`, `404`, `409`, `500`)
- `DELETE /api/libros/{id}` — Eliminar un libro (`204`, `404`, `500`)

### Reservas (`/api/libros/{id}/reservas`)
- `POST /api/libros/{id}/reservas` — Reservar ejemplares y descontar stock (`200`, `400`, `404`, `409`, `422`, `500`)

## Reglas de validación

- `titulo`, `autor` e `isbn` obligatorios (`isbn` de 13 dígitos numéricos y único).
- `stock` entero mayor o igual a `0`.
- En reservas: valida existencia del libro (`404`), cantidad mayor a `0` (`400`), stock disponible (`409` si es `0`) y stock suficiente (`422` si supera el stock actual).
