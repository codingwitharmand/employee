package com.cwa.employee.repository;

import com.cwa.employee.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e WHERE e.department.name = :department")
    List<Employee> findAllByDepartment(String department);

    @NativeQuery("SELECT e.* FROM employees e JOIN addresses a ON e.address_id = a.id WHERE a.city = :city")
    List<Employee> findAllByCity(String city);

    List<Employee> findAllBySalaryGreaterThan(Double salary);

    List<Employee> findAll(Sort sort);

    Page<Employee> findAll(Pageable pageable);
}
