package com.example.service;

import com.example.model.Student;
import com.example.model.Subject;

import jakarta.jws.WebService;

import java.util.List;

/**
 * Implementation of the Student SOAP Web Service.
 *
 * Provides operations related to student data.
 */
@WebService(endpointInterface = "com.example.service.StudentService")
public class StudentServiceImpl implements StudentService {

    @Override
    public Student getStudentById(int id) {

        List<Subject> subjects = List.of(
                new Subject("Mathematics", 5),
                new Subject("Physics", 4)
        );

        return new Student(
                "John",
                "Doe",
                22,
                8.7f,
                true,
                'A',
                subjects
        );
    }

    @Override
    public String getServiceStatus() {
        return "Student SOAP Service is running";
    }
}
