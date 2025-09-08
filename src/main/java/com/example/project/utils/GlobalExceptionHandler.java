package com.example.project.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice   // tells Spring to apply globally to all controllers
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(IllegalArgumentException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("messages", ex.getMessage().split(", ")); // split into list
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // You can add more handlers if needed, e.g. DataAccessException, NullPointerException etc.
}

