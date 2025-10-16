package com.cwa.employee.repository;

import com.cwa.employee.entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@ActiveProfiles("test")
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void testFindAll() {
        var employees = (List<Employee>) employeeRepository.findAll();

        assertEquals(10, employees.size());
    }

    @Test
    void testFindAllByDepartment() {
        var employees = employeeRepository.findAllByDepartment("Engineering");

        assertEquals(4, employees.size());
    }

    @Test
    void testFindAllByCity() {
        var employees = employeeRepository.findAllByCity("Paris");

        assertEquals(0, employees.size());
    }

    @Test
    void testFindAllBySalaryGreaterThan() {
        var employees = employeeRepository.findAllBySalaryGreaterThan(100000.0);

        assertEquals(2, employees.size());
    }

}
