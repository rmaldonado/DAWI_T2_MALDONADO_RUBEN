package com.cibertec.t2.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.t2.dto.LibroRequest;
import com.cibertec.t2.dto.LibroResponse;
import com.cibertec.t2.entity.Libro;
import com.cibertec.t2.exception.BadRequestException;
import com.cibertec.t2.exception.DuplicateIsbnException;
import com.cibertec.t2.exception.InsufficientStockException;
import com.cibertec.t2.exception.OutOfStockException;
import com.cibertec.t2.exception.ResourceNotFoundException;
import com.cibertec.t2.repository.LibroRepository;
import com.cibertec.t2.service.LibroService;

/**
 * Implementacion de las reglas de negocio para el CRUD y reserva de libros.
 */
@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository libroRepository;

    public LibroServiceImpl(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<LibroResponse> listarTodos() {
        return libroRepository.findAll()
                .stream()
                .map(LibroResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LibroResponse obtenerPorId(Long id) {
        return LibroResponse.fromEntity(buscarLibroPorId(id));
    }

    @Override
    @Transactional
    public LibroResponse registrar(LibroRequest request) {
        String isbnLimpio = request.getIsbn().trim();
        if (libroRepository.existsByIsbn(isbnLimpio)) {
            throw new DuplicateIsbnException("Ya existe un libro registrado con el ISBN: " + isbnLimpio);
        }

        Libro libro = new Libro();
        aplicarDatos(libro, request, isbnLimpio);
        Libro guardado = libroRepository.save(libro);
        return LibroResponse.fromEntity(guardado);
    }

    @Override
    @Transactional
    public LibroResponse actualizar(Long id, LibroRequest request) {
        Libro libro = buscarLibroPorId(id);
        String isbnLimpio = request.getIsbn().trim();

        if (libroRepository.existsByIsbnAndIdNot(isbnLimpio, id)) {
            throw new DuplicateIsbnException("El ISBN " + isbnLimpio + " ya pertenece a otro libro");
        }

        aplicarDatos(libro, request, isbnLimpio);
        Libro actualizado = libroRepository.save(libro);
        return LibroResponse.fromEntity(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Libro libro = buscarLibroPorId(id);
        libroRepository.delete(libro);
    }

    @Override
    @Transactional
    public LibroResponse reservarEjemplares(Long id, Integer cantidad) {
        Libro libro = buscarLibroPorId(id);

        if (cantidad == null || cantidad <= 0) {
            throw new BadRequestException("La cantidad solicitada debe ser mayor que cero");
        }

        if (libro.getStock() == null || libro.getStock() <= 0) {
            throw new OutOfStockException("El libro con ID " + id + " no tiene stock disponible");
        }

        if (cantidad > libro.getStock()) {
            throw new InsufficientStockException(
                    "Cantidad solicitada (" + cantidad + ") supera el stock disponible (" + libro.getStock() + ")");
        }

        libro.setStock(libro.getStock() - cantidad);
        Libro actualizado = libroRepository.save(libro);
        return LibroResponse.fromEntity(actualizado);
    }

    private Libro buscarLibroPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el libro con ID: " + id));
    }

    private void aplicarDatos(Libro libro, LibroRequest request, String isbnLimpio) {
        libro.setTitulo(request.getTitulo().trim());
        libro.setAutor(request.getAutor().trim());
        libro.setIsbn(isbnLimpio);
        libro.setStock(request.getStock());
    }
}