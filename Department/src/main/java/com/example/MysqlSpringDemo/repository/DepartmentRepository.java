package com.example.MysqlSpringDemo.repository;



import com.example.MysqlSpringDemo.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, String> {
}

