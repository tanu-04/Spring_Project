package com.example.MysqlSpringDemo.controller;


import com.example.MysqlSpringDemo.model.Job;
import com.example.MysqlSpringDemo.service.JobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    // POST
    @PostMapping
    public Job create(@RequestBody Job job) {
        return service.create(job);
    }

    // GET ALL
    @GetMapping
    public List<Job> getAll() {
        return service.getAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Job getById(@PathVariable String id) {
        return service.getById(id);
    }

    // PUT
    @PutMapping("/{id}")
    public Job update(@PathVariable String id, @RequestBody Job job) {
        return service.update(id, job);
    }

    // DELETE BY ID
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable String id) {
        service.deleteById(id);
        return "Job deleted";
    }

    // DELETE ALL
    @DeleteMapping
    public String deleteAll() {
        service.deleteAll();
        return "All jobs deleted";
    }
}

