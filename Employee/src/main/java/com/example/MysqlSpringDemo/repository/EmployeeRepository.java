package com.example.MysqlSpringDemo.repository;



import com.example.MysqlSpringDemo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
}

