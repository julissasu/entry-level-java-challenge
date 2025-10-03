package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    // initialize with some mock data
    public EmployeeService() {
        employees.add(new EmployeeImpl(
                UUID.fromString("123e4567-e89b-12d3-a456-426614174000"),
                "John",
                "Doe",
                null,
                95000,
                30,
                "Software Engineer",
                "john.doe@example.com",
                Instant.parse("2025-04-29T10:15:30.00Z"),
                null));

        employees.add(new EmployeeImpl(
                UUID.fromString("550e8400-e29b-41d4-a716-446655440000"),
                "Jane",
                "Smith",
                null,
                70000,
                25,
                "Talent Acquisition Specialist",
                "jane.smith@example.com",
                Instant.parse("2010-11-08T10:15:30.00Z"),
                Instant.parse("2023-05-15T10:15:30.00Z")));
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        for (Employee employee : employees) {
            if (employee.getUuid().equals(uuid)) {
                return employee;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    public Employee createEmployee(Employee employee) {
        if (employee.getUuid() == null) {
            employee.setUuid(UUID.randomUUID());
        }
        employees.add(employee);
        return employee;
    }
}
