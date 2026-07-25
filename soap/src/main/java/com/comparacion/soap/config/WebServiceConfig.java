package com.comparacion.soap.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

/**
 * Configuracion central del servicio SOAP.
 *
 * - MessageDispatcherServlet: recibe y enruta los mensajes SOAP entrantes.
 * - DefaultWsdl11Definition: genera automaticamente el contrato WSDL
 *   a partir del esquema XSD (suma.xsd), disponible en:
 *   http://localhost:8081/ws/suma.wsdl
 */
@EnableWs
@Configuration
public class WebServiceConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            WebApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "suma")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema sumaSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("SumaPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://comparacion.com/soap/suma");
        wsdl11Definition.setSchema(sumaSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema sumaSchema() {
        return new SimpleXsdSchema(new ClassPathResource("xsd/suma.xsd"));
    }
}
