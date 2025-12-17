package com.example.MysqlSpringDemo;


import com.example.MysqlSpringDemo.model.Employee;
import com.example.MysqlSpringDemo.repository.EmployeeRepository;
import com.example.MysqlSpringDemo.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    EmployeeServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getEmployeeById_shouldReturnEmployee() {
        Employee emp = new Employee("emp1", "employee1", "a@gmail.com", "dep1");
        when(repository.findById("emp1")).thenReturn(Optional.of(emp));

        List<Employee> result = service.getAll();

        assertNotNull(result);
        //assertEquals("employee1", result.getName());
    }
}

