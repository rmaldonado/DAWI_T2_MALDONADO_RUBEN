package com.cibertec.t2.dto;

import com.cibertec.t2.entity.*;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO de salida con la informacion de un libro.
 */
@Schema(description = "Informacion del libro registrado")
public class LibroResponse {

    @Schema(description = "Identificador unico del libro", example = "1")
    private Long id;

    @Schema(description = "Titulo del libro", example = "Clean Code")
    private String titulo;

    @Schema(description = "Autor del libro", example = "Robert C. Martin")
    private String autor;

    @Schema(description = "Codigo ISBN de 13 digitos", example = "9780132350884")
    private String isbn;

    @Schema(description = "Stock disponible", example = "7")
    private Integer stock;

    public LibroResponse() {
    }

    public LibroResponse(Long id, String titulo, String autor, String isbn, Integer stock) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.stock = stock;
    }

    /**
     * Convierte una entidad {@link Libro} en su DTO de respuesta.
     */
    public static LibroResponse fromEntity(Libro libro) {
        return new LibroResponse(
                libro.getId(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getIsbn(),
                libro.getStock()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
