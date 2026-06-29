package com.example.springboot_testing_suite.repository;

import com.example.springboot_testing_suite.entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository repository;

    @Test
    void testSaveEmployee() {

        Employee employee =
                new Employee(
                        null,
                        "John",
                        5000);

        Employee saved =
                repository.save(employee);

        assertNotNull(saved.getId());
    }
}

