package com.example.MysqlSpringDemo;


import com.example.MysqlSpringDemo.controller.DepartmentController;
import com.example.MysqlSpringDemo.model.Department;
import com.example.MysqlSpringDemo.service.DepartmentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DepartmentController.class)
class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DepartmentService departmentService;

    @Autowired
    private ObjectMapper objectMapper;

    /* CREATE */
    @Test
    void createDepartment_shouldReturnDepartment() throws Exception {
        Department dept = new Department("dep1", "Cloud");

        when(departmentService.create(any(Department.class)))
                .thenReturn(dept);

        mockMvc.perform(post("/departments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dept)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("dep1"))
                .andExpect(jsonPath("$.name").value("Cloud"));
    }

    /* GET BY ID */
    @Test
    void getDepartmentById_shouldReturnDepartment() throws Exception {
        Department dept = new Department("dep1", "Cloud");

        when(departmentService.getById("dep1")).thenReturn(dept);

        mockMvc.perform(get("/departments/dep1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("dep1"))
                .andExpect(jsonPath("$.name").value("Cloud"));
    }

    /* GET ALL */
    @Test
    void getAllDepartments_shouldReturnList() throws Exception {
        List<Department> departments = List.of(
                new Department("dep1", "Cloud"),
                new Department("dep2", "AI")
        );

        when(departmentService.getAll()).thenReturn(departments);

        mockMvc.perform(get("/departments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value("dep1"))
                .andExpect(jsonPath("$[1].name").value("AI"));
    }
}

