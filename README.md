# Comparación SOAP vs REST — Servicio de Suma

Melki Bladimir Ortiz Martinez.
0905-23-6329
Seccion A

Proyecto académico que implementa **la misma operación (sumar dos números)**
usando dos estilos de servicios distintos:

- **SOAP** (contract-first, con Spring-WS) → contrato definido en `wsdl/servicio.wsdl` / `soap/src/main/resources/xsd/suma.xsd`
- **REST** (Spring Boot) → endpoint `POST /api/suma` con JSON

## 📁 Estructura del repositorio

```
comparacion-soap-rest/
│
├── README.md
├── .gitignore
├── pom.xml                # POM padre (agrega los módulos soap y rest)
├── soap/                  # Módulo del servicio SOAP
│   ├── pom.xml
│   └── src/main/java/com/comparacion/soap/
│       ├── SoapApplication.java
│       ├── config/WebServiceConfig.java
│       └── endpoint/SumaEndpoint.java
├── rest/                  # Módulo del servicio REST
│   ├── pom.xml
│   └── src/main/java/com/comparacion/rest/
│       ├── RestApplication.java
│       ├── controller/SumaController.java
│       └── dto/{SumaRequest,SumaResponse}.java
└── wsdl/
    └── servicio.wsdl      # Copia de referencia del contrato WSDL
```

## 🧰 Requisitos del proyecto

| Herramienta | Versión usada |
|---|---|
| Java (JDK) | 17 o superior |
| Maven | 3.9+ (usa el `mvn` embebido / `mvnw` si se agrega wrapper) |
| Spring Boot | 3.3.4 |
| Framework SOAP | Spring-WS (`spring-ws-core`) + `jaxb2-maven-plugin` (genera clases desde el XSD) |
| Framework REST | Spring Boot Web (`spring-boot-starter-web`) |

No se requiere base de datos ni servidor de aplicaciones externo: cada
módulo levanta su propio servidor embebido (Tomcat).

- **SOAP** corre en el puerto **8081**
- **REST** corre en el puerto **8080**

## ▶️ Instrucciones para ejecutar el proyecto

### 1. Compilar todo el proyecto (desde la raíz)

```bash
cd comparacion-soap-rest
mvn clean install
```

Esto compila el módulo `soap` (generando las clases `SumaRequest` /
`SumaResponse` a partir de `xsd/suma.xsd`) y el módulo `rest`.

### 2. Levantar el servicio SOAP

```bash
cd soap
mvn spring-boot:run
```

El servicio queda disponible en `http://localhost:8081/ws`.

### 3. Levantar el servicio REST (en otra terminal)

```bash
cd rest
mvn spring-boot:run
```

El servicio queda disponible en `http://localhost:8080`.

> Ambos servicios pueden ejecutarse simultáneamente porque usan puertos distintos.

## 🧪 Cómo consumir el servicio SOAP

### Ver el contrato (WSDL)

```bash
curl http://localhost:8081/ws/suma.wsdl
```

Esto devuelve el WSDL generado automáticamente por Spring-WS a partir del
XSD (`soap/src/main/resources/xsd/suma.xsd`). Una copia de referencia está
guardada en `wsdl/servicio.wsdl`.

### Invocar la operación con `curl`

```bash
curl -X POST http://localhost:8081/ws \
  -H "Content-Type: text/xml; charset=utf-8" \
  -d '<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:sum="http://comparacion.com/soap/suma">
  <soapenv:Header/>
  <soapenv:Body>
     <sum:SumaRequest>
        <sum:numero1>5</sum:numero1>
        <sum:numero2>3</sum:numero2>
     </sum:SumaRequest>
  </soapenv:Body>
</soapenv:Envelope>'
```

**Respuesta esperada:**

```xml
<SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/">
   <SOAP-ENV:Header/>
   <SOAP-ENV:Body>
      <ns2:SumaResponse xmlns:ns2="http://comparacion.com/soap/suma">
         <ns2:resultado>8.0</ns2:resultado>
      </ns2:SumaResponse>
   </SOAP-ENV:Body>
</SOAP-ENV:Envelope>
```

### Invocar con SoapUI

1. Nuevo proyecto SOAP → pegar la URL `http://localhost:8081/ws/suma.wsdl`
2. SoapUI genera automáticamente la petición de ejemplo a partir del WSDL
3. Completar `numero1` y `numero2` y ejecutar (Enviar/Submit)

## 🌐 Cómo consumir el servicio REST

### Con `curl`

```bash
curl -X POST http://localhost:8080/api/suma \
  -H "Content-Type: application/json" \
  -d '{"numero1": 5, "numero2": 3}'
```

**Respuesta esperada (200 OK):**

```json
{
  "resultado": 8.0
}
```

### Caso de error (400 Bad Request)

```bash
curl -i -X POST http://localhost:8080/api/suma \
  -H "Content-Type: application/json" \
  -d '{"numero1": 5}'
```

```json
{
  "error": "numero2: numero2 es obligatorio"
}
```

### Con Postman

1. Método `POST` → URL `http://localhost:8080/api/suma`
2. Body → `raw` → `JSON`: `{"numero1": 5, "numero2": 3}`
3. Enviar → debe responder `200 OK` con el JSON del resultado

## 📸 Capturas de las pruebas

> Agregar aquí las capturas de pantalla de las ejecuciones realizadas con
> Postman / `curl`, por ejemplo:
<img width="2438" height="500" alt="Curl SOAP" src="https://github.com/user-attachments/assets/27d60487-c6f8-4e1f-b842-7128bc9eb1c1" />
<img width="2560" height="1506" alt="Postman ejemplo malo" src="https://github.com/user-attachments/assets/b8e5c895-498f-49ec-80ec-e3485f5834c2" />
<img width="2560" height="1510" alt="Postman captura" src="https://github.com/user-attachments/assets/b0107bd2-fac1-4209-943e-3e0758fc6cda" />


---

## 🔍 Comparación entre SOAP y REST

Al desarrollar ambos servicios se notó que SOAP requiere definir primero un
contrato rígido (XSD/WSDL) del cual se generan las clases de Java, lo que
aporta un tipado fuerte y validación estructural automática, pero añade
pasos de configuración (generación de código, mensajes XML más verbosos,
namespaces) y hace más lento el ciclo de prueba manual. REST, en cambio,
fue más sencillo y rápido de implementar: solo se definió un endpoint HTTP
que recibe y devuelve JSON, sin necesidad de un contrato previo ni de
generación de código, apoyándose directamente en las convenciones de HTTP
(verbos, códigos de estado) para expresar la semántica de la operación.
Consideraríamos usar SOAP en integraciones empresariales que exigen
contratos formales, transacciones o estándares como WS-Security (por
ejemplo, sistemas bancarios o gubernamentales), mientras que REST resulta
más adecuado para APIs públicas, aplicaciones web/móviles y servicios que
priorizan simplicidad, ligereza y rapidez de integración.
