package com.comparacion.rest.dto;

import jakarta.validation.constraints.NotNull;

/**
 * Cuerpo de la peticion JSON esperado por POST /api/suma:
 * { "numero1": 5, "numero2": 3 }
 */
public class SumaRequest {

    @NotNull(message = "numero1 es obligatorio")
    private Double numero1;

    @NotNull(message = "numero2 es obligatorio")
    private Double numero2;

    public SumaRequest() {
    }

    public SumaRequest(Double numero1, Double numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    public Double getNumero1() {
        return numero1;
    }

    public void setNumero1(Double numero1) {
        this.numero1 = numero1;
    }

    public Double getNumero2() {
        return numero2;
    }

    public void setNumero2(Double numero2) {
        this.numero2 = numero2;
    }
}
