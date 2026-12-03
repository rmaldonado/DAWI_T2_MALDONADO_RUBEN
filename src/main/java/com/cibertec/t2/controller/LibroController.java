package com.cibertec.t2.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cibertec.t2.dto.ErrorResponse;
import com.cibertec.t2.dto.LibroRequest;
import com.cibertec.t2.dto.LibroResponse;
import com.cibertec.t2.dto.ReservaRequest;
import com.cibertec.t2.service.LibroService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

/**
 * Controlador REST para la gestion de libros y reserva de ejemplares.
 */
@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @Operation(
            tags = {"Libros"},
            summary = "Registrar un libro",
            operationId = "crearLibro"
    )
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "201",
                description = "Libro creado correctamente",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = LibroResponse.class))
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Datos de entrada inválidos",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "409",
                description = "El ISBN ya existe",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Error interno del servidor",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        )
    })
    @PostMapping
    public ResponseEntity<LibroResponse> crearLibro(@Valid @RequestBody LibroRequest request) {
        LibroResponse creado = libroService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(
            tags = {"Libros"},
            summary = "Listar todos los libros",
            operationId = "listarLibros"
    )
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Listado obtenido correctamente",
                content = @Content(
                        mediaType = "application/json",
                        array = @ArraySchema(schema = @Schema(implementation = LibroResponse.class))
                )
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Error interno del servidor",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        )
    })
    @GetMapping
    public ResponseEntity<List<LibroResponse>> listarLibros() {
        return ResponseEntity.ok(libroService.listarTodos());
    }

    @Operation(
            tags = {"Libros"},
            summary = "Buscar libro por ID",
            operationId = "buscarLibro"
    )
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Libro encontrado",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = LibroResponse.class))
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Libro no encontrado",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Error interno del servidor",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<LibroResponse> buscarLibro(
            @Parameter(description = "Identificador del libro", example = "1", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(libroService.obtenerPorId(id));
    }

    @Operation(
            tags = {"Libros"},
            summary = "Actualizar un libro",
            operationId = "actualizarLibro"
    )
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Libro actualizado correctamente",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = LibroResponse.class))
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Datos inválidos",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Libro no encontrado",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "409",
                description = "ISBN perteneciente a otro libro",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Error interno del servidor",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<LibroResponse> actualizarLibro(
            @Parameter(description = "Identificador del libro", example = "1", required = true)
            @PathVariable Long id,
            @Valid @RequestBody LibroRequest request) {
        return ResponseEntity.ok(libroService.actualizar(id, request));
    }

    @Operation(
            tags = {"Libros"},
            summary = "Eliminar un libro",
            operationId = "eliminarLibro"
    )
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "204",
                description = "Libro eliminado correctamente",
                content = @Content
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Libro no encontrado",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Error interno del servidor",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(
            @Parameter(description = "Identificador del libro", example = "1", required = true)
            @PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            tags = {"Reservas"},
            summary = "Reservar ejemplares de un libro",
            description = "Verifica la existencia del libro, valida la cantidad solicitada, "
                    + "comprueba el stock disponible y descuenta los ejemplares reservados.",
            operationId = "reservarLibro"
    )
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Reserva procesada correctamente",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = LibroResponse.class))
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Cantidad inválida o JSON incorrecto",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Libro no encontrado",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "409",
                description = "No existe stock disponible",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "422",
                description = "Stock insuficiente para la reserva",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Error interno del servidor",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        )
    })
    @PostMapping("/{id}/reservas")
    public ResponseEntity<LibroResponse> reservarLibro(
            @Parameter(description = "Identificador del libro", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ReservaRequest.class),
                            examples = {
                                @ExampleObject(
                                        name = "reservaValida",
                                        summary = "Reserva válida",
                                        value = "{\"cantidad\": 3}"
                                ),
                                @ExampleObject(
                                        name = "cantidadNegativa",
                                        summary = "Cantidad negativa",
                                        value = "{\"cantidad\": -5}"
                                ),
                                @ExampleObject(
                                        name = "stockInsuficiente",
                                        summary = "Solicitud superior al stock",
                                        value = "{\"cantidad\": 100}"
                                )
                            }
                    )
            )
            @Valid @RequestBody ReservaRequest request) {
        return ResponseEntity.ok(libroService.reservarEjemplares(id, request.getCantidad()));
    }
}