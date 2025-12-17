package com.example.MysqlSpringDemo.controller;


import com.example.MysqlSpringDemo.model.Payroll;
import com.example.MysqlSpringDemo.service.PayrollService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/payrolls")
public class PayrollController {

    private final PayrollService service;

    public PayrollController(PayrollService service) {
        this.service = service;
    }

    @PostMapping
    public Payroll create(@RequestBody Payroll payroll) {
        return service.create(payroll);
    }

    @GetMapping
    public List<Payroll> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Payroll update(@PathVariable String id,
                          @RequestBody Payroll payroll) {
        return service.update(id, payroll);
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable String id) {
        service.deleteById(id);
        return "Payroll deleted";
    }

    @DeleteMapping
    public String deleteAll() {
        service.deleteAll();
        return "All payroll records deleted";
    }
}
