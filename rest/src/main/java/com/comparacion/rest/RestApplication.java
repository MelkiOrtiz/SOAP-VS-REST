package com.comparacion.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del servicio REST.
 * Levanta un servidor embebido en el puerto 8080 que expone la operacion
 * de suma mediante el endpoint POST /api/suma, devolviendo JSON.
 */
@SpringBootApplication
public class RestApplication {
    public static void main(String[] args) {
        SpringApplication.run(RestApplication.class, args);
    }
}
