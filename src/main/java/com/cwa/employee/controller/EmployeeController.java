package com.cwa.employee.controller;

import com.cwa.employee.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
