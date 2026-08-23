package com.aerolinea.vuelos;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

// @RestControllerAdvice: intercepta las excepciones lanzadas por cualquier @RestController
// de la aplicación, en un único sitio centralizado, en vez de repetir try/catch en cada método
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(VueloNoEncontradoException.class)
    public ResponseEntity<ErrorResponse> manejarVueloNoEncontrado(VueloNoEncontradoException ex) {
        ErrorResponse error = new ErrorResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

}
