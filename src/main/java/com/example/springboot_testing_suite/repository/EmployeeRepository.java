package com.example.springboot_testing_suite.repository;

import com.example.springboot_testing_suite.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

