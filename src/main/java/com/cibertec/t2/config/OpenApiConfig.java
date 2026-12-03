package com.cibertec.t2.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;

/**
 * Configuracion de OpenAPI 3 / Swagger UI para la documentacion de la API.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bibliotecaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Biblioteca API")
                        .description("API REST para gestión de libros y reservas")
                        .version("1.0.0"))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor local")))
                .tags(List.of(
                        new Tag()
                                .name("Libros")
                                .description("Operaciones CRUD de libros"),
                        new Tag()
                                .name("Reservas")
                                .description("Gestión de reservas de ejemplares")));
    }
}
