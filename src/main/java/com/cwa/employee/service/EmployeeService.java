package com.cwa.employee.service;

import com.cwa.employee.entity.Address;
import com.cwa.employee.entity.Department;
import com.cwa.employee.entity.Employee;
import com.cwa.employee.entity.Project;
import com.cwa.employee.repository.AddressRepository;
import com.cwa.employee.repository.DepartmentRepository;
import com.cwa.employee.repository.EmployeeRepository;
import com.cwa.employee.repository.ProjectRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final AddressRepository addressRepository;
    private final ProjectRepository projectRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository, AddressRepository addressRepository, ProjectRepository projectRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.addressRepository = addressRepository;
        this.projectRepository = projectRepository;
    }

    @Transactional
    public void onboardNewEmployee() {
        var address = new Address();
        address.setStreet("123 Rue LeMarchand");
        address.setCity("Paris");
        address.setPostalCode("75008");

        var savedAddress = addressRepository.save(address);

        var project = new Project();
        project.setName("Project X");

        var savedProject = projectRepository.save(project);

        var department = new Department();
        department.setName("Engineering");

        var savedDepartment = departmentRepository.save(department);

        var employee = new Employee();
        employee.setEmployeeId("EMP0001");
        employee.setName("John Doe");
        employee.setEmail("john.doe@example.com");
        employee.setPhone("0123456789");
        employee.setJobTitle("Software Engineer");
        employee.setHireDate(LocalDate.now());
        employee.setSalary(50000.0);
        employee.setDepartment(savedDepartment);
        employee.setAddress(savedAddress);
        employee.getProjects().add(savedProject);

        employeeRepository.save(employee);
    }

    public List<Employee> getAllSortedEmployees(String sortBy, String direction) {
        final var sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return employeeRepository.findAll(sort);
    }

    public Page<Employee> getAllEmployees(int page, int size, String sortBy, String direction) {
        final var sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        var pageable = PageRequest.of(page, size, sort);
        return employeeRepository.findAll(pageable);
    }
}
