package com.ecom.ecom.exceptions;

import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

// intercept all requests and handle exceptions globally
@RestControllerAdvice 
public class GlobalExceptionHandler {
    
    @ExceptionHandler 
    public ResponseEntity<Map<String,String>> handleException(MethodArgumentNotValidException e) {

        Map<String,String> repsonse = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach(
            error -> {
                String fieldName = ((FieldError) error).getField();
                String message = error.getDefaultMessage();
                repsonse.put(fieldName, message);
            }
        );
        return new ResponseEntity<Map<String,String>>(repsonse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> myResourceNotFoundException(ResourceNotFoundException e) {
        return new ResponseEntity<String>(e.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<String> apiException(ApiException e) {
        return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
    }
}
