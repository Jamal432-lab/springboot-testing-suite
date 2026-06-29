package com.example.springboot_testing_suite.service;
import com.example.springboot_testing_suite.entity.Employee;
import com.example.springboot_testing_suite.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void testGetAllEmployees() {

        Employee emp =
                new Employee(1L, "John", 5000);

        when(repository.findAll())
                .thenReturn(List.of(emp));

        List<Employee> employees =
                service.getAllEmployees();

        assertEquals(1, employees.size());

        verify(repository, times(1))
                .findAll();
    }
}

