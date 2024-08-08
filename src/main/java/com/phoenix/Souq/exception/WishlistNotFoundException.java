package com.phoenix.Souq.exception;

public class WishlistNotFoundException extends RuntimeException {

    public WishlistNotFoundException(String message) {
        super(message);
    }

    public WishlistNotFoundException() {
        super();
    }

    public WishlistNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public WishlistNotFoundException(Throwable cause) {
        super(cause);
    }

    public WishlistNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }


}
