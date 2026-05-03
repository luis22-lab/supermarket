package com.supermarket.exception;

import jakarta.faces.context.ExceptionHandler;
import jakarta.faces.context.ExceptionHandlerFactory;


public class GlobalJsfExceptionHandlerFactory extends ExceptionHandlerFactory {

    private final ExceptionHandlerFactory factory;

    public GlobalJsfExceptionHandlerFactory(ExceptionHandlerFactory factory) {
        this.factory = factory;
    }

    @Override
    public ExceptionHandler getExceptionHandler() {
        return new GlobalExceptionHandler(factory.getExceptionHandler());
    }
}
