package com.supermarket.customers.domain.exception;

public class DomainSecurityException extends DomainException{

    public DomainSecurityException(String msg, int code) {
        super(msg, code);
    }

    public DomainSecurityException(String message, Throwable cause, int code, String msg) {
        super(message, cause, code, msg);
    }
}
