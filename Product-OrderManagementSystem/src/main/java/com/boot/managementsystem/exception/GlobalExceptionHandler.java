package com.boot.managementsystem.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    public ResponseEntity<String>handleRunTime(RuntimeException ex){
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
