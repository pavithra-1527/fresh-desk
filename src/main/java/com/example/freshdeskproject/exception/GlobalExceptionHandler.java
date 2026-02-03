/*package com.example.freshdeskproject.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidation(
            MethodArgumentNotValidException ex) {

        if (ex.getBindingResult() == null ||
            ex.getBindingResult().getFieldErrors().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body("Validation error");
        }

        String message = ex.getBindingResult()
                           .getFieldErrors()
                           .get(0)
                           .getDefaultMessage();

        return ResponseEntity.badRequest().body(message);
    }
}
*/