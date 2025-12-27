package com.example.municipaloffice.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class DailyAttendanceSummary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long summaryId;
    @OneToOne
    @JoinColumn(name = "attendance_log_id")
    private AttendanceLog attendanceLog;
    private String employeeCode;
    private LocalDate date;
    private String status;

    public DailyAttendanceSummary() {
    }
    
    public DailyAttendanceSummary(AttendanceLog attendanceLog, String employeeCode, LocalDate date, String status) {
        this.attendanceLog = attendanceLog;
        this.employeeCode = employeeCode;
        this.date = date;
        this.status = status;
    }

    public Long getSummaryId() {
        return summaryId;
    }
    public void setSummaryId(Long summaryId) {
        this.summaryId = summaryId;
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
