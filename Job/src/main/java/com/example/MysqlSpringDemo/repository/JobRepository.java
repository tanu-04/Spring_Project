package com.example.MysqlSpringDemo.repository;


import com.example.MysqlSpringDemo.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, String> {
}
