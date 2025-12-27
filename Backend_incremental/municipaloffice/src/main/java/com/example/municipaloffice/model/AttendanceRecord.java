package com.example.municipaloffice.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceRecordId;
    private String employeeCode;
    private LocalDate date;
    private String status;
    @OneToOne
    @JoinColumn(name = "attendance_log_id")
    private AttendanceLog attendanceLog;

    public AttendanceRecord() {
    }
    
    public AttendanceRecord(String employeeCode, LocalDate date, String status, AttendanceLog attendanceLog) {
        this.employeeCode = employeeCode;
        this.date = date;
        this.status = status;
        this.attendanceLog = attendanceLog;
    }

    public Long getAttendanceRecordId() {
        return attendanceRecordId;
    }
    public void setAttendanceRecordId(Long attendanceRecordId) {
        this.attendanceRecordId = attendanceRecordId;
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
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public AttendanceLog getAttendanceLog() {
        return attendanceLog;
    }
    public void setAttendanceLog(AttendanceLog attendanceLog) {
        this.attendanceLog = attendanceLog;
    }
}
