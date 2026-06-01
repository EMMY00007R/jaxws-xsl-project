package com.example.service;

import com.example.model.Student;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

/**
 * SOAP Web Service interface
 * for student operations.
 */
@WebService
public interface StudentService {

    @WebMethod
    Student getStudentById(int id);

    @WebMethod
    String getServiceStatus();
}
