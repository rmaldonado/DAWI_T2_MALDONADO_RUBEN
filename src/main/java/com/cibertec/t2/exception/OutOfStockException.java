package com.cibertec.t2.exception;

/**
 * Excepcion lanzada cuando un libro no cuenta con stock disponible para reserva.
 */
public class OutOfStockException extends RuntimeException {

    public OutOfStockException(String message) {
        super(message);
    }
}
