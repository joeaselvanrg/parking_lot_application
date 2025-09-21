package com.parking.App.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleAnyException(Exception e) {
        Map<String, String> msg = new HashMap<>();
        msg.put("errors", e.getMessage());
        return new ResponseEntity<Map<String, String>>(msg, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidEntityExceptions(MethodArgumentNotValidException e) {
        Map<String, String> err = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach(error -> {
            String fname = ((FieldError) error).getField();
            String msg = error.getDefaultMessage();
            err.put(fname, msg);
        });
        return new ResponseEntity<Map<String, String>>(err, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
