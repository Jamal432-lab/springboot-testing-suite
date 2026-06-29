package com.example.springboot_testing_suite.integation;


import com.example.springboot_testing_suite.entity.Employee;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment =
        SpringBootTest.WebEnvironment.RANDOM_PORT)
class EmployeeIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void testCreateEmployee() {

        Employee employee =
                new Employee(
                        null,
                        "John",
                        5000);

        Employee response =
                restTemplate.postForObject(
                        "/employees",
                        employee,
                        Employee.class);

        assertNotNull(response);
        assertEquals("John",
                response.getName());
    }
}
