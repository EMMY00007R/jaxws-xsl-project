# JAX-WS SOAP Web Service Project

## Run Service

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="com.example.endpoint.ServicePublisher"
```

## WSDL

http://localhost:8080/student-service?wsdl

## Generate SOAP Client

```bash
wsimport -keep -p com.example.generated http://localhost:8080/student-service?wsdl
```

## Run Tests

```bash
mvn test
```
