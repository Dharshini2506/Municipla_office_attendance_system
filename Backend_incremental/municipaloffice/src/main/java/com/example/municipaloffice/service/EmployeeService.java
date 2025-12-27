package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.municipaloffice.dto.EmployeeDTO;
import com.example.municipaloffice.model.Employee;

public interface EmployeeService {
    
    EmployeeDTO saveEmployee(Employee employee);
    Page<EmployeeDTO> getAllEmployeesWithPage(int page, int size, String sortBy);
    EmployeeDTO getEmployeeById(Long employeeId);
    EmployeeDTO updateEmployeeById(Long employeeId, Employee updateEmployee);
    List<EmployeeDTO> getAllEmployees();
}
