package com.comparacion.soap.endpoint;

import com.comparacion.soap.model.SumaRequest;
import com.comparacion.soap.model.SumaResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

/**
 * Endpoint SOAP para la operacion "suma".
 *
 * Nota: SumaRequest y SumaResponse son clases GENERADAS automaticamente
 * por el plugin jaxb2-maven-plugin a partir del contrato xsd/suma.xsd
 * durante "mvn generate-sources" / "mvn compile". No se editan a mano.
 */
@Endpoint
public class SumaEndpoint {

    private static final String NAMESPACE_URI = "http://comparacion.com/soap/suma";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "SumaRequest")
    @ResponsePayload
    public SumaResponse suma(@RequestPayload SumaRequest request) {
        SumaResponse response = new SumaResponse();
        response.setResultado(request.getNumero1() + request.getNumero2());
        return response;
    }
}
