package com.SpringSecurity.SpringSecurity.exception;

import com.SpringSecurity.SpringSecurity.dto.ErrorResponse;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse>
    handleUserAlreadyExists(
            UserAlreadyExistsException ex){

        return new ResponseEntity<>(
                new ErrorResponse(
                        ex.getMessage(),
                        400,
                        LocalDateTime.now()
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(
            InvalidCredentialsException.class
    )
    public ResponseEntity<ErrorResponse>
    handleInvalidCredentials(
            InvalidCredentialsException ex){

        return new ResponseEntity<>(
                new ErrorResponse(
                        ex.getMessage(),
                        401,
                        LocalDateTime.now()
                ),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(
            RefreshTokenExpiredException.class
    )
    public ResponseEntity<ErrorResponse>
    handleRefreshTokenExpired(
            RefreshTokenExpiredException ex){

        return new ResponseEntity<>(
                new ErrorResponse(
                        ex.getMessage(),
                        401,
                        LocalDateTime.now()
                ),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse>
    handleGenericException(
            Exception ex){

        return new ResponseEntity<>(
                new ErrorResponse(
                        ex.getMessage(),
                        500,
                        LocalDateTime.now()
                ),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}