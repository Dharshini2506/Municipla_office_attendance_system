package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.municipaloffice.dto.EmployeeDTO;
import com.example.municipaloffice.exception.EmployeeNotFoundException;
import com.example.municipaloffice.model.Employee;
import com.example.municipaloffice.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    
    @Autowired
    public EmployeeRepository employeeRepository;

    private EmployeeDTO mapToDTO(Employee employee) {
        return new EmployeeDTO(
            employee.getEmployeeId(),
            employee.getEmpCode(),
            employee.getName(),
            employee.getEmail(),
            employee.getDepartment()
        );
    }

    private List<EmployeeDTO> mapToDTOList(List<Employee> employees) {
        return employees.stream().map(this::mapToDTO).toList();
    }

    public EmployeeDTO saveEmployee(Employee employee) {
        return mapToDTO(employeeRepository.save(employee));
    }

    public Page<EmployeeDTO> getAllEmployeesWithPage(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return employeeRepository.findAll(pageable).map(this::mapToDTO);
    }

    public EmployeeDTO getEmployeeById(Long employeeId) {
        return mapToDTO(employeeRepository.findById(employeeId)
        .orElseThrow(() -> new EmployeeNotFoundException("Employee with id "+employeeId+" is not found")));
    }

    public EmployeeDTO updateEmployeeById(Long employeeId, Employee updateEmployee) {
        Employee employee = employeeRepository.findById(employeeId)
        .orElseThrow(() -> new EmployeeNotFoundException("Employee with id "+employeeId+" is not found"));

        employee.setEmpCode(updateEmployee.getEmpCode());
        employee.setName(updateEmployee.getName());
        employee.setEmail(updateEmployee.getEmail());
        employee.setDepartment(updateEmployee.getDepartment());
        return mapToDTO(employeeRepository.save(employee));
    }

    public List<EmployeeDTO> getAllEmployees() {
        return mapToDTOList(employeeRepository.findAll());
    }
}
