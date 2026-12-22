package com.example.employeevalidation.employee;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public Employee createEmployee(EmployeeDto dto) {

        if (employeeRepository.existsByEmail(dto.email())) {
            throw new DuplicateEmailException("Email already exists");
        }

        Employee employee = new Employee(
            dto.name(),
            dto.email(),
            dto.salary()
        );

        return employeeRepository.save(employee);
    }
}
