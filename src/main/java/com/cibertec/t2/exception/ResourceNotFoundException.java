package com.cibertec.t2.exception;

/**
 * Excepcion lanzada cuando el recurso solicitado no existe.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
