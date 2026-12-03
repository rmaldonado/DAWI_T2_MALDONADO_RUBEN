package com.cibertec.t2.exception;

/**
 * Excepcion lanzada cuando se intenta registrar o actualizar un ISBN ya existente.
 */
public class DuplicateIsbnException extends RuntimeException {

    public DuplicateIsbnException(String message) {
        super(message);
    }
}
