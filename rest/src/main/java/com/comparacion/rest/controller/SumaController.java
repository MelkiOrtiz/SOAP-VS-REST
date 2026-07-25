package com.comparacion.rest.controller;

import com.comparacion.rest.dto.SumaRequest;
import com.comparacion.rest.dto.SumaResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Expone la misma operacion que el servicio SOAP (suma de dos numeros),
 * pero siguiendo el estilo REST: orientado a recursos, sobre HTTP,
 * con JSON como formato de intercambio y codigos de estado HTTP.
 */
@RestController
public class SumaController {

    @PostMapping(value = "/api/suma", consumes = "application/json", produces = "application/json")
    public ResponseEntity<SumaResponse> suma(@Valid @RequestBody SumaRequest request) {
        double resultado = request.getNumero1() + request.getNumero2();
        return ResponseEntity.ok(new SumaResponse(resultado));
    }

    // Devuelve 400 Bad Request con detalle del error cuando faltan
    // o son invalidos los campos numero1 / numero2
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarValidacion(MethodArgumentNotValidException ex) {
        String mensaje = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .orElse("Datos invalidos");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", mensaje));
    }
}
