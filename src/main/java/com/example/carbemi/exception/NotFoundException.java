package com.example.carbemi.exception;

public class NotFoundException extends RuntimeException {

    private final String code;

    public String getCode() {
        return code;
    }

    public NotFoundException(String code , String message) {
        super(message);
        this.code=code;
    }
}
