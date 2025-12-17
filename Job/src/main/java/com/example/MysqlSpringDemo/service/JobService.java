package com.example.MysqlSpringDemo.service;


import com.example.MysqlSpringDemo.model.Job;
import com.example.MysqlSpringDemo.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository repository;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    // POST
    public Job create(Job job) {
        return repository.save(job);
    }

    // GET ALL
    public List<Job> getAll() {
        return repository.findAll();
    }

    // GET BY ID
    public Job getById(String id) {
        return repository.findById(id).orElse(null);
    }

    // PUT
    public Job update(String id, Job job) {
        Job existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setTitle(job.getTitle());
        existing.setLocation(job.getLocation());
        existing.setEmployeeId(job.getEmployeeId());

        return repository.save(existing);
    }

    // DELETE BY ID
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    // DELETE ALL
    public void deleteAll() {
        repository.deleteAll();
    }
}

