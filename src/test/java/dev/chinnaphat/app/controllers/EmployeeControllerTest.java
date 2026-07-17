package dev.chinnaphat.app.controllers;

import dev.chinnaphat.app.models.Employee;
import dev.chinnaphat.app.services.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import dev.chinnaphat.app.exceptions.EmployeeNotFoundException;
import dev.chinnaphat.app.exceptions.GlobalExceptionHandler;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class EmployeeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private EmployeeController employeeController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(employeeController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void shouldReturnAllEmployees() throws Exception {
        Employee emp = new Employee();
        emp.setId(1);
        emp.setFirstName("Aiko");
        emp.setDepartment("Product");

        when(employeeService.getAllEmployees()).thenReturn(List.of(emp));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Aiko"));
    }

    @Test
    void shouldFilterEmployeesByDepartment() throws Exception {
        Employee emp = new Employee();
        emp.setId(2);
        emp.setFirstName("David");
        emp.setDepartment("Human Resources");

        when(employeeService.getEmployeesByDepartment("Human Resources")).thenReturn(List.of(emp));

        mockMvc.perform(get("/api/employees").param("department", "Human Resources"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].department").value("Human Resources"));
    }

    @Test
    void shouldReturnEmployeeById() throws Exception {
        Employee emp = new Employee();
        emp.setId(3);
        emp.setFirstName("Wei");

        when(employeeService.getEmployeeById(3)).thenReturn(emp);

        mockMvc.perform(get("/api/employees/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.firstName").value("Wei"));
    }

    @Test
    void shouldReturn404WhenEmployeeNotFound() throws Exception {
        when(employeeService.getEmployeeById(99)).thenThrow(new EmployeeNotFoundException("Employee not found"));

        mockMvc.perform(get("/api/employees/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Employee not found"));
    }

    @Test
    void shouldReturn400WhenEmployeeIdIsInvalid() throws Exception {
        mockMvc.perform(get("/api/employees/asgard"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid request parameter"));
    }
}
