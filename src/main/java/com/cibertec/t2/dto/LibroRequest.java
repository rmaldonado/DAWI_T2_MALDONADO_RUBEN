package com.cibertec.t2.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para registrar o actualizar un libro.
 */
@Schema(description = "Datos requeridos para registrar o actualizar un libro")
public class LibroRequest {

    @Schema(description = "Titulo del libro", example = "Clean Code", minLength = 1, maxLength = 150)
    @JsonAlias("titutlo")
    @NotBlank(message = "El titulo es obligatorio")
    @Size(min = 1, max = 150, message = "El titulo debe tener entre 1 y 150 caracteres")
    private String titulo;

    @Schema(description = "Autor del libro", example = "Robert C. Martin", minLength = 1, maxLength = 100)
    @NotBlank(message = "El autor es obligatorio")
    @Size(min = 1, max = 100, message = "El autor debe tener entre 1 y 100 caracteres")
    private String autor;

    @Schema(description = "Codigo ISBN de 13 digitos", example = "9780132350884", pattern = "^[0-9]{13}$")
    @NotBlank(message = "El ISBN es obligatorio")
    @Pattern(regexp = "^[0-9]{13}$", message = "El ISBN debe tener exactamente 13 digitos")
    private String isbn;

    @Schema(description = "Cantidad disponible en stock", example = "10", minimum = "0")
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock debe ser mayor o igual a cero")
    private Integer stock;

    public LibroRequest() {
    }

    public LibroRequest(String titulo, String autor, String isbn, Integer stock) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.stock = stock;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
