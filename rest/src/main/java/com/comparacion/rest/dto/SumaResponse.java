package com.comparacion.rest.dto;

/**
 * Cuerpo de la respuesta JSON devuelto por POST /api/suma:
 * { "resultado": 8.0 }
 */
public class SumaResponse {

    private Double resultado;

    public SumaResponse() {
    }

    public SumaResponse(Double resultado) {
        this.resultado = resultado;
    }

    public Double getResultado() {
        return resultado;
    }

    public void setResultado(Double resultado) {
        this.resultado = resultado;
    }
}
