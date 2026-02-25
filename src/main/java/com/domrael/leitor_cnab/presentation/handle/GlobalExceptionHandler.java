package com.domrael.leitor_cnab.presentation.handle;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception e) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(
                        LocalDateTime.now(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        "Erro interno inesperado"
                ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValitation(MethodArgumentNotValidException e) {
        Map<String, String> menssagens = new HashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(error -> menssagens.put(error.getField(), error.getDefaultMessage())                );

        String mensagensCombinadas = menssagens.entrySet()
                .stream()
                .map(entry -> entry.getKey() + ": " + entry.getValue())
                .reduce((m1, m2) -> m1 + "/n" + m2)
                .orElse("Erro de validação");

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST.value(),
                        mensagensCombinadas
                ));
    }

}
