package com.phoenix.Souq.exception;

public class CustomerSupportNotFoundException extends RuntimeException {

    public CustomerSupportNotFoundException() {
        super();
    }

    public CustomerSupportNotFoundException(String message) {
        super(message);
    }

    public CustomerSupportNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public CustomerSupportNotFoundException(Throwable cause) {
        super(cause);
    }

    protected CustomerSupportNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
