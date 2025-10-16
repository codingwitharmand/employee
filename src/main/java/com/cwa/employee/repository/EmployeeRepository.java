package com.cwa.employee.repository;

import com.cwa.employee.entity.Employee;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface EmployeeRepository extends CrudRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e WHERE e.department.name = :department")
    List<Employee> findAllByDepartment(String department);

    @NativeQuery("SELECT e.* FROM employees e JOIN addresses a ON e.address_id = a.id WHERE a.city = :city")
    List<Employee> findAllByCity(String city);

    List<Employee> findAllBySalaryGreaterThan(Double salary);
}
