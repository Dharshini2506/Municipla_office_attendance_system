package com.example.municipaloffice.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.*;

@Entity
public class AttendanceLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceId;
    private String employeeCode;
    private LocalDate date;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;
    private Integer ward;
    private String location;
    @Enumerated(EnumType.STRING)
    private AttendanceLogStatus status;

    public AttendanceLog() {
    }
    public AttendanceLog(String employeeCode, LocalDate date, LocalTime checkInTime, LocalTime checkOutTime,
            Integer ward, String location, AttendanceLogStatus status) {
        this.employeeCode = employeeCode;
        this.date = date;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.ward = ward;
        this.location = location;
        this.status = status;
    }
    public Long getAttendanceId() {
        return attendanceId;
    }
    public void setAttendanceId(Long attendanceId) {
        this.attendanceId = attendanceId;
    }
    public String getEmployeeCode() {
        return employeeCode;
    }
    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public LocalTime getCheckInTime() {
        return checkInTime;
    }
    public void setCheckInTime(LocalTime checkInTime) {
        this.checkInTime = checkInTime;
    }
    public LocalTime getCheckOutTime() {
        return checkOutTime;
    }
    public void setCheckOutTime(LocalTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }
    public Integer getWard() {
        return ward;
    }
    public void setWard(Integer ward) {
        this.ward = ward;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public AttendanceLogStatus getStatus() {
        return status;
    }
    public void setStatus(AttendanceLogStatus status) {
        this.status = status;
    }

    
}
