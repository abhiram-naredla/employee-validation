package com.example.employeevalidation.employee;

import java.net.URI;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(
            @Valid @RequestBody EmployeeDto dto) {

        Employee savedEmployee = employeeService.createEmployee(dto);

        URI location = URI.create("/api/employees/" + savedEmployee.getId());

        return ResponseEntity
                .created(location)
                .body(savedEmployee);
    }
}
