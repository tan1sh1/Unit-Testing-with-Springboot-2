package org.example.controller;

import org.example.entity.Employee;
import org.example.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void testGetEmployeeByIdFound() throws Exception {
        Employee emp = new Employee(1L, "John", "IT");
        Mockito.when(employeeService.getEmployeeById(1L)).thenReturn(emp);

        mockMvc.perform(get("/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"))
                .andExpect(jsonPath("$.department").value("IT"));
    }

    @Test
    void testGetEmployeeByIdNotFound() throws Exception {
        Mockito.when(employeeService.getEmployeeById(anyLong())).thenThrow(new RuntimeException("Employee not found"));

        mockMvc.perform(get("/employees/2"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetEmployeesByDepartment() throws Exception {
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "John", "IT"),
                new Employee(2L, "Jane", "IT")
        );
        Mockito.when(employeeService.getEmployeesByDepartment("IT")).thenReturn(employees);

        mockMvc.perform(get("/employees/department/IT"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("John"))
                .andExpect(jsonPath("$[1].name").value("Jane"));
    }
}