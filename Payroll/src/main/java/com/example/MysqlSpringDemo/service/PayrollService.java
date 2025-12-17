package com.example.MysqlSpringDemo.service;


import com.example.MysqlSpringDemo.dto.EmployeeDTO;
import com.example.MysqlSpringDemo.model.Payroll;
import com.example.MysqlSpringDemo.repository.PayrollRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PayrollService {

    private final PayrollRepository repository;
    private final RestTemplate restTemplate;

    public PayrollService(PayrollRepository repository,
                          RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    // POST
    public Payroll create(Payroll payroll) {
        return repository.save(payroll);
    }

    // GET ALL
    public List<Payroll> getAll() {
        return repository.findAll();
    }

    // GET BY ID (WITH EMPLOYEE DATA)
//    public Map<String, Object> getById(String id) {
//        Payroll payroll = repository.findById(id).orElse(null);
//        if (payroll == null) return null;
//
//        EmployeeDTO employee = restTemplate.getForObject(
//                "http://localhost:8082/employees/" + payroll.getEmployeeId(),
//                EmployeeDTO.class
//        );
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("payroll", payroll);
//        response.put("employee", employee);
//
//        return response;
//    }
    public Map<String, Object> getById(String id) {

        Payroll payroll = repository.findById(id).orElse(null);
        if (payroll == null) return null;

        Map<String, Object> response =
                restTemplate.getForObject(
                        "http://localhost:8082/employees/" + payroll.getEmployeeId(),
                        Map.class
                );

        Map<String, Object> empMap = (Map<String, Object>) response.get("employee");

        EmployeeDTO employee = new EmployeeDTO();
        employee.setId((String) empMap.get("id"));
        employee.setName((String) empMap.get("name"));
        employee.setEmail((String) empMap.get("email"));
        employee.setDepartmentId((String) empMap.get("departmentId"));

        Map<String, Object> finalResponse = new HashMap<>();
        finalResponse.put("payroll", payroll);
        finalResponse.put("employee", employee);

        return finalResponse;
    }

    // PUT
    public Payroll update(String id, Payroll p) {
        Payroll existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setSalary(p.getSalary());
        existing.setPayDate(p.getPayDate());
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
