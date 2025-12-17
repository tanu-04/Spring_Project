package com.example.MysqlSpringDemo.service;



import com.example.MysqlSpringDemo.model.Department;
import com.example.MysqlSpringDemo.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    public Department create(Department department) {
        return repository.save(department);
    }

    public Department getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public List<Department> getAll() {
        return repository.findAll();
    }

}
