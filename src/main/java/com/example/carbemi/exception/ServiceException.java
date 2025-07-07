package com.example.carbemi.exception;

public class ServiceException extends RuntimeException {

    private final String code;

    public String getCode() {
        return code;
    }

    public ServiceException(String code , String message) {
        super(message);
        this.code=code;
    }
}
