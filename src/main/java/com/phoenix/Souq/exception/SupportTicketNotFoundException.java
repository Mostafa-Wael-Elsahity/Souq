package com.phoenix.Souq.exception;

public class SupportTicketNotFoundException extends RuntimeException {

    public SupportTicketNotFoundException() {
        super();
    }

    public SupportTicketNotFoundException(String message) {
        super(message);
    }

    public SupportTicketNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public SupportTicketNotFoundException(Throwable cause) {
        super(cause);
    }

    protected SupportTicketNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
