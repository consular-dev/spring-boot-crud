package com.example.crudproject.service;

import com.example.crudproject.model.Employee;
import com.example.crudproject.repository.EmployeeRepository;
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

    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {

        Employee employee = repository.findById(id).orElse(null);

        if (employee != null) {
            employee.setName(employeeDetails.getName());
            employee.setEmail(employeeDetails.getEmail());

            return repository.save(employee);
        }

        return null;
    }

    public String deleteEmployee(Long id) {

        Employee employee = repository.findById(id).orElse(null);

        if (employee == null) {
            return "Employee not found";
        }

        repository.deleteById(id);
        return "Employee deleted successfully";
    }
}