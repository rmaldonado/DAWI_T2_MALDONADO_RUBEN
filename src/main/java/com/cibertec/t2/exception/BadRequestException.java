package com.cibertec.t2.exception;

/**
 * Excepcion lanzada cuando los datos enviados en la solicitud son invalidos.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
