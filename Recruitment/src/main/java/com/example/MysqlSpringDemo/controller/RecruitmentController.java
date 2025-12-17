package com.example.MysqlSpringDemo.controller;


import com.example.MysqlSpringDemo.model.Recruitment;
import com.example.MysqlSpringDemo.service.RecruitmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recruitments")
public class RecruitmentController {

    private final RecruitmentService service;

    public RecruitmentController(RecruitmentService service) {
        this.service = service;
    }

    @PostMapping
    public Recruitment create(@RequestBody Recruitment recruitment) {
        return service.create(recruitment);
    }

    @GetMapping
    public List<Recruitment> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Recruitment update(@PathVariable String id,
                              @RequestBody Recruitment recruitment) {
        return service.update(id, recruitment);
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable String id) {
        service.deleteById(id);
        return "Recruitment deleted";
    }

    @DeleteMapping
    public String deleteAll() {
        service.deleteAll();
        return "All recruitment records deleted";
    }
}
