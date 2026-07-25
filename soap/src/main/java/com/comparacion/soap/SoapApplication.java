package com.comparacion.soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del servicio SOAP.
 * Al ejecutarse, levanta un servidor embebido (por defecto en el puerto 8081,
 * ver application.properties) que expone la operacion "suma" mediante SOAP,
 * junto con su WSDL en /ws/suma.wsdl
 */
@SpringBootApplication
public class SoapApplication {
    public static void main(String[] args) {
        SpringApplication.run(SoapApplication.class, args);
    }
}
