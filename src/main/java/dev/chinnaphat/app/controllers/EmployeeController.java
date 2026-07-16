package dev.chinnaphat.app.controllers;

import dev.chinnaphat.app.models.Employee;
import dev.chinnaphat.app.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping
    public List<Employee> getEmployees(@RequestParam(required = false) final String department) {
        if (department == null || department.isBlank()) {
            return employeeService.getAllEmployees();
        }

        return employeeService.getEmployeesByDepartment(department);
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable final Integer id) {
        return employeeService.getEmployeeById(id);
    }
}
