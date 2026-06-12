package com.SpringSecurity.SpringSecurity.exception;

public class RefreshTokenExpiredException
        extends RuntimeException {

    public RefreshTokenExpiredException(String message) {
        super(message);
    }
}