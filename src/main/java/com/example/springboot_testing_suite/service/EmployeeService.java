package com.example.springboot_testing_suite.service;


import com.example.springboot_testing_suite.entity.Employee;
import com.example.springboot_testing_suite.repository.EmployeeRepository;
import com.example.springboot_testing_suite.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }
}

