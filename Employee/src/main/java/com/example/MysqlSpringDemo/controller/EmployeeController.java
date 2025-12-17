package com.example.MysqlSpringDemo.controller;

import com.example.MysqlSpringDemo.model.Employee;
import com.example.MysqlSpringDemo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        return service.create(employee);
    }

    @GetMapping("/{id}")
    public Map<String, Object> getEmployee(@PathVariable String id) {
        return service.getEmployeeWithDepartment(id);
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }
}

