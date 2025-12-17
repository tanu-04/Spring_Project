package com.example.MysqlSpringDemo;


import com.example.MysqlSpringDemo.model.Recruitment;
import com.example.MysqlSpringDemo.repository.RecruitmentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestTemplate;

import java.util.*;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RecruitmentApplicationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private RecruitmentRepository repository;

    @MockBean
    private RestTemplate restTemplate;

    /* ---------------- CREATE ---------------- */
    @Test
    void createRecruitment_shouldReturnRecruitment() throws Exception {
        Recruitment r = new Recruitment("rec1", "emp1", "Selected", "2025-01-10");

        when(repository.save(any())).thenReturn(r);

        mockMvc.perform(post("/recruitments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(r)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("rec1"))
                .andExpect(jsonPath("$.employeeId").value("emp1"));
    }

    /* ---------------- GET ALL ---------------- */
    @Test
    void getAllRecruitments_shouldReturnList() throws Exception {
        when(repository.findAll()).thenReturn(List.of(
                new Recruitment("rec1", "emp1", "Selected", "2025-01-10")
        ));

        mockMvc.perform(get("/recruitments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("Selected"));
    }

    /* ---------------- GET BY ID (WITH EMPLOYEE) ---------------- */
    @Test
    void getRecruitmentById_shouldReturnRecruitmentAndEmployee() throws Exception {
        Recruitment r = new Recruitment("rec1", "emp1", "Selected", "2025-01-10");
        when(repository.findById("rec1")).thenReturn(Optional.of(r));

        Map<String, Object> emp = new HashMap<>();
        emp.put("id", "emp1");
        emp.put("name", "employee1");
        emp.put("email", "tanu@gmail.com");
        emp.put("departmentId", "dep1");

        Map<String, Object> employeeResponse = new HashMap<>();
        employeeResponse.put("employee", emp);

        when(restTemplate.getForObject(anyString(), eq(Map.class)))
                .thenReturn(employeeResponse);

        mockMvc.perform(get("/recruitments/rec1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.recruitment.id").value("rec1"))
                .andExpect(jsonPath("$.employee.name").value("employee1"));
    }

    /* ---------------- UPDATE ---------------- */
    @Test
    void updateRecruitment_shouldUpdateStatus() throws Exception {
        Recruitment existing = new Recruitment("rec1", "emp1", "Pending", "2025-01-01");
        Recruitment updated = new Recruitment(null, null, "Selected", "2025-01-10");

        when(repository.findById("rec1")).thenReturn(Optional.of(existing));
        when(repository.save(any())).thenReturn(existing);

        mockMvc.perform(put("/recruitments/rec1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Selected"));
    }

    /* ---------------- DELETE BY ID ---------------- */
    @Test
    void deleteRecruitmentById_shouldReturnMessage() throws Exception {
        mockMvc.perform(delete("/recruitments/rec1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Recruitment deleted"));
    }

    /* ---------------- DELETE ALL ---------------- */
    @Test
    void deleteAllRecruitments_shouldReturnMessage() throws Exception {
        mockMvc.perform(delete("/recruitments"))
                .andExpect(status().isOk())
                .andExpect(content().string("All recruitment records deleted"));
    }
}

