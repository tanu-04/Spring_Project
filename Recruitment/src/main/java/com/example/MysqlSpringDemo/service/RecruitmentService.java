package com.example.MysqlSpringDemo.service;


import com.example.MysqlSpringDemo.dto.EmployeeDTO;
import com.example.MysqlSpringDemo.model.Recruitment;
import com.example.MysqlSpringDemo.repository.RecruitmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RecruitmentService {

    private final RecruitmentRepository repository;
    private final RestTemplate restTemplate;

    public RecruitmentService(RecruitmentRepository repository,
                              RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    // POST
    public Recruitment create(Recruitment recruitment) {
        return repository.save(recruitment);
    }

    // GET ALL
    public List<Recruitment> getAll() {
        return repository.findAll();
    }

    // GET BY ID (WITH EMPLOYEE DATA)
//    public Map<String, Object> getById(String id) {
//        Recruitment recruitment = repository.findById(id).orElse(null);
//        if (recruitment == null) return null;
//
//        EmployeeDTO employee = restTemplate.getForObject(
//                "http://localhost:8082/employees/" + recruitment.getEmployeeId(),
//                EmployeeDTO.class
//        );
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("recruitment", recruitment);
//        response.put("employee", employee);
//
//        return response;
//    }
    public Map<String, Object> getById(String id) {

        Recruitment recruitment = repository.findById(id).orElse(null);
        if (recruitment == null) return null;

        Map<String, Object> response =
                restTemplate.getForObject(
                        "http://localhost:8082/employees/" + recruitment.getEmployeeId(),
                        Map.class
                );

        System.out.println("Employee Service Response: " + response);

        Map<String, Object> empMap =
                (Map<String, Object>) response.get("employee");

        EmployeeDTO employee = new EmployeeDTO();
        employee.setId((String) empMap.get("id"));
        employee.setName((String) empMap.get("name"));
        employee.setEmail((String) empMap.get("email"));
        employee.setDepartmentId((String) empMap.get("departmentId"));

        Map<String, Object> finalResponse = new HashMap<>();
        finalResponse.put("recruitment", recruitment);
        finalResponse.put("employee", employee);

        return finalResponse;
    }

    // PUT
    public Recruitment update(String id, Recruitment r) {
        Recruitment existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setStatus(r.getStatus());
        existing.setInterviewDate(r.getInterviewDate());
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
