package com.example.MysqlSpringDemo.service;





import com.example.MysqlSpringDemo.dto.DepartmentDTO;
import com.example.MysqlSpringDemo.model.Employee;
import com.example.MysqlSpringDemo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final RestTemplate restTemplate;

    public EmployeeService(EmployeeRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public Employee create(Employee employee) {
        return repository.save(employee);
    }

    public Map<String, Object> getEmployeeWithDepartment(String id) {
        Employee employee = repository.findById(id).orElse(null);

        if (employee == null) return null;

        DepartmentDTO department = restTemplate.getForObject(
                "http://localhost:8081/departments/" + employee.getDepartmentId(),
                DepartmentDTO.class
        );

        Map<String, Object> response = new HashMap<>();
        response.put("employee", employee);
        response.put("department", department);

        return response;
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }
}
