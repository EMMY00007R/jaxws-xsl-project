package com.example.endpoint;

import com.example.service.StudentServiceImpl;

import jakarta.xml.ws.Endpoint;
/**
 * Publishes the SOAP Web Service endpoint.
 *
 * Starts the JAX-WS server.
 */
public class ServicePublisher {

    private static final String SERVICE_URL =
            "http://localhost:8080/student-service";

    public static void main(String[] args) {

        Endpoint.publish(SERVICE_URL, new StudentServiceImpl());

        System.out.println("SOAP Web Service published at:");
        System.out.println(SERVICE_URL + "?wsdl");
    }
}
