package dev.chinnaphat.app.services;

import dev.chinnaphat.app.exceptions.EmployeeNotFoundException;
import dev.chinnaphat.app.models.Employee;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Service
public class EmployeeService {
    private final List<Employee> employees;

    public EmployeeService(final ObjectMapper objectMapper) throws IOException {

        final ClassPathResource resource = new ClassPathResource("employees.json");

        try (final InputStream inputStream = resource.getInputStream()) {
            employees = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Employee>>() {
                    }
            );
        }
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public List<Employee> getEmployeesByDepartment(final String department) {
        return employees.stream()
                .filter(employee ->
                        employee.getDepartment().equalsIgnoreCase(department))
                .toList();
    }

    public Employee getEmployeeById(final Integer id) {
        return employees.stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found"));
    }
}
