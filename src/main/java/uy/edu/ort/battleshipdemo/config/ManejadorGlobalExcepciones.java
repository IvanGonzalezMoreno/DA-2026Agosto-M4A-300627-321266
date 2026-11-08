package uy.edu.ort.battleshipdemo.config;

import uy.edu.ort.battleshipdemo.modelo.BatallaException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {
    @ExceptionHandler(BatallaException.class)
    public ResponseEntity<String> manejarException(BatallaException ex) {
        return ResponseEntity.status(299).body(ex.getMessage());
    }
}