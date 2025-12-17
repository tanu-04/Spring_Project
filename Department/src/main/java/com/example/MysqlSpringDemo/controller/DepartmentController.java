package com.example.MysqlSpringDemo.controller;


import com.example.MysqlSpringDemo.model.Department;
import com.example.MysqlSpringDemo.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public Department create(@RequestBody Department department) {
        return service.create(department);
    }

    @GetMapping("/{id}")
    public Department get(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping
    public List<Department> getAll() {
        return service.getAll();
    }
}
