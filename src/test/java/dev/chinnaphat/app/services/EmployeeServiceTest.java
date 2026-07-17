package dev.chinnaphat.app.services;

import dev.chinnaphat.app.exceptions.EmployeeNotFoundException;
import dev.chinnaphat.app.models.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() throws IOException {
        // To verify the service works with the actual data source
        employeeService = new EmployeeService(new ObjectMapper());
    }

    @Test
    void shouldLoadAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();

        assertFalse(employees.isEmpty(), "Employees list should not be empty");
    }

    @Test
    void shouldFilterByDepartmentCaseInsensitive() {
        List<Employee> hrEmployees = employeeService.getEmployeesByDepartment("human RESOURCES");

        assertFalse(hrEmployees.isEmpty(), "Should find employees in Human Resources");
        assertTrue(
                hrEmployees.stream()
                        .allMatch(emp -> emp.getDepartment().equalsIgnoreCase("Human Resources")),
                "All returned employees should belong to the requested department");
    }

    @Test
    void shouldReturnEmployeeById() {
        Employee employee = employeeService.getEmployeeById(1);

        assertNotNull(employee);
        assertEquals(1, employee.getId());

        assertTrue(
                employee.getFirstName() != null && !employee.getFirstName().isBlank(),
                "Employee should have a valid first name");
    }

    @Test
    void shouldThrowExceptionWhenEmployeeNotFound() {
        EmployeeNotFoundException exception = assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.getEmployeeById(9999));

        assertEquals("Employee not found", exception.getMessage());
    }
}
