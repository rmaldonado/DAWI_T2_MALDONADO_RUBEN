package com.cibertec.t2.service;

import java.util.List;

import com.cibertec.t2.dto.LibroRequest;
import com.cibertec.t2.dto.LibroResponse;

/**
 * Contrato de logica de negocio para la gestion y reserva de libros.
 */
public interface LibroService {

    List<LibroResponse> listarTodos();

    LibroResponse obtenerPorId(Long id);

    LibroResponse registrar(LibroRequest request);

    LibroResponse actualizar(Long id, LibroRequest request);

    void eliminar(Long id);

    LibroResponse reservarEjemplares(Long id, Integer cantidad);
}