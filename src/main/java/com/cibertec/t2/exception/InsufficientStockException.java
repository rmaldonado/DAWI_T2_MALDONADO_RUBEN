package com.cibertec.t2.exception;

/**
 * Excepcion lanzada cuando la cantidad solicitada supera el stock disponible.
 */
public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(String message) {
        super(message);
    }
}
