package com.example.MysqlSpringDemo;


import com.example.MysqlSpringDemo.controller.PayrollController;
import com.example.MysqlSpringDemo.model.Payroll;
import com.example.MysqlSpringDemo.service.PayrollService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PayrollController.class)
class PayrollControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PayrollService payrollService;

    @Test
    void getPayrollById_shouldReturnPayroll() throws Exception {

        Payroll payroll = new Payroll(
                "pay1",
                "emp1",
                50000.0,
                "2025-01-30"
        );

        Map<String, Object> response = new HashMap<>();
        response.put("payroll", payroll);

        when(payrollService.getById("pay1")).thenReturn(response);

        mockMvc.perform(get("/payrolls/pay1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.payroll.id").value("pay1"))
                .andExpect(jsonPath("$.payroll.salary").value(50000.0));
    }
}




