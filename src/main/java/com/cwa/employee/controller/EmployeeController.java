package com.cwa.employee.controller;

import com.cwa.employee.entity.Employee;
import com.cwa.employee.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/onboard")
    public ResponseEntity<Void> onboardNewEmployee() {
        employeeService.onboardNewEmployee();
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<Employee> getAllSortedEmployees(
            @RequestParam(defaultValue = "name", required = false) String sortBy,
            @RequestParam(defaultValue = "asc", required = false) String direction
    ) {
        return employeeService.getAllSortedEmployees(sortBy, direction);
    }

    @GetMapping("/paginate")
    public Page<Employee> getAllEmployees(
            @RequestParam(defaultValue = "0", required = false) int page,
            @RequestParam(defaultValue = "5", required = false) int size,
            @RequestParam(defaultValue = "name", required = false) String sortBy,
            @RequestParam(defaultValue = "asc", required = false) String direction) {
        return employeeService.getAllEmployees(page, size, sortBy, direction);
    }
}
