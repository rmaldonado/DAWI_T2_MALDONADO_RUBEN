package com.cibertec.t2.repository;

import com.cibertec.t2.entity.Libro;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio Spring Data JPA para operaciones CRUD y consultas sobre {@link Libro}.
 */
public interface LibroRepository extends JpaRepository<Libro, Long> {

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Long id);
}
