package com.clean.supermarket.customers.domain.exception;

public class DomainException extends RuntimeException{

    private int code;
    private String msg;

    public DomainException(String message, int code, String msg) {
        super(message);
        this.code = code;
        this.msg = msg;
    }

    public DomainException(String message, Throwable cause, int code, String msg) {
        super(message, cause);
        this.code = code;
        this.msg = msg;
    }

    public DomainException(Throwable cause, int code, String msg) {
        super(cause);
        this.code = code;
        this.msg = msg;
    }
}
