package org.example.service;

import org.example.entity.Employee;
import org.example.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testGetEmployeeByIdFound() {
        Employee emp = new Employee(1L, "John", "IT");
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(emp));

        Employee result = employeeService.getEmployeeById(1L);
        assertEquals("John", result.getName());
        assertEquals("IT", result.getDepartment());
    }

    @Test
    void testGetEmployeeByIdNotFound() {
        when(employeeRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> employeeService.getEmployeeById(2L));
    }

    @Test
    void testGetEmployeesByDepartment() {
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "John", "IT"),
                new Employee(2L, "Jane", "IT")
        );
        when(employeeRepository.findByDepartment("IT")).thenReturn(employees);

        List<Employee> result = employeeService.getEmployeesByDepartment("IT");
        assertEquals(2, result.size());
        assertEquals("Jane", result.get(1).getName());
    }
}