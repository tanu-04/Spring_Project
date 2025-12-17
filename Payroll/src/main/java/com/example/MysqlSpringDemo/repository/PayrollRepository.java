package com.example.MysqlSpringDemo.repository;


import com.example.MysqlSpringDemo.model.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, String> {
}
