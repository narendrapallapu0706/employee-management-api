package com.narendra.employee.service;

import com.narendra.employee.dto.EmployeeRequestDTO;
import com.narendra.employee.dto.EmployeeResponseDTO;
import com.narendra.employee.entity.Employee;
import com.narendra.employee.exception.DuplicateResourceException;
import com.narendra.employee.exception.ResourceNotFoundException;
import com.narendra.employee.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private EmployeeRequestDTO sampleDto() {
        EmployeeRequestDTO dto = new EmployeeRequestDTO();
        dto.setName("Narendra");
        dto.setEmail("narendra@gmail.com");
        dto.setDepartment("IT");
        dto.setSalary(50000.0);
        return dto;
    }

    @Test
    void createEmployee_success() {
        EmployeeRequestDTO dto = sampleDto();
        Employee saved = new Employee("Narendra", "narendra@gmail.com", "IT", 50000.0);
        saved.setId(1L);

        when(employeeRepository.existsByEmail(dto.getEmail())).thenReturn(false);
        when(employeeRepository.save(any(Employee.class))).thenReturn(saved);

        EmployeeResponseDTO result = employeeService.createEmployee(dto);

        assertEquals(1L, result.getId());
        assertEquals("Narendra", result.getName());
        verify(employeeRepository).save(any(Employee.class));
    }

    @Test
    void createEmployee_duplicateEmail_throwsException() {
        EmployeeRequestDTO dto = sampleDto();
        when(employeeRepository.existsByEmail(dto.getEmail())).thenReturn(true);

        assertThrows(DuplicateResourceException.class,
                () -> employeeService.createEmployee(dto));

        verify(employeeRepository, never()).save(any());
    }

    @Test
    void getEmployeeById_notFound_throwsException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(99L));
    }

    @Test
    void updateEmployee_duplicateEmail_throwsException() {
        EmployeeRequestDTO dto = sampleDto();
        Employee existing = new Employee("Old", "old@gmail.com", "HR", 30000.0);
        existing.setId(3L);

        when(employeeRepository.findById(3L)).thenReturn(Optional.of(existing));
        when(employeeRepository.existsByEmailAndIdNot(dto.getEmail(), 3L)).thenReturn(true);

        assertThrows(DuplicateResourceException.class,
                () -> employeeService.updateEmployee(3L, dto));

        verify(employeeRepository, never()).save(any());
    }

    @Test
    void deleteEmployee_success() {
        Employee existing = new Employee("Narendra", "narendra@gmail.com", "IT", 50000.0);
        existing.setId(1L);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(existing));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository).delete(existing);
    }
}