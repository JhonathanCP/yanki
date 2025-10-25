package com.jcentti.yanki.config.exceptionHandler.exception;

public class NotAvailableException extends RuntimeException {
    public NotAvailableException() {
    }

    public NotAvailableException(String message) {
        super(message);
    }

    public NotAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
