package com.example.service;

import com.example.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceImplTest {

    private final StudentServiceImpl service =
            new StudentServiceImpl();

    @Test
    void shouldReturnStudent() {

        Student student = service.getStudentById(1);

        assertNotNull(student);
        assertEquals("John", student.getFirstName());
    }

    @Test
    void shouldReturnServiceStatus() {

        String status = service.getServiceStatus();

        assertEquals(
                "Student SOAP Service is running",
                status
        );
    }
}
