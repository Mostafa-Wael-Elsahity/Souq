package com.phoenix.Souq.exception;


public class DeliveryNotFoundException extends RuntimeException {
    public DeliveryNotFoundException(String message) {
        super(message);
    }

    public DeliveryNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public DeliveryNotFoundException(Throwable cause) {
        super(cause);
    }

    public DeliveryNotFoundException() {
        super();
    }

    public DeliveryNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
