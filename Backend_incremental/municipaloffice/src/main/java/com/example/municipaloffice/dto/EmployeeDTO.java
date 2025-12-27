package com.example.municipaloffice.dto;

public class EmployeeDTO {
    private Long employeeId;
    private String empCode;
    private String name;
    private String email;
    private String department;

    public EmployeeDTO() {
    }
    public EmployeeDTO(Long employeeId, String empCode, String name, String email, String department) {
        this.employeeId = employeeId;
        this.empCode = empCode;
        this.name = name;
        this.email = email;
        this.department = department;
    }
    public Long getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
    public String getEmpCode() {
        return empCode;
    }
    public void setEmpCode(String empCode) {
        this.empCode = empCode;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    
}
