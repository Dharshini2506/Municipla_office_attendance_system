package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.municipaloffice.model.AttendanceLog;

public interface AttendanceLogService {
    
    AttendanceLog saveAttendanceLog(AttendanceLog attendance);
    Page<AttendanceLog> getAllAttendanceLogsWithPage(int page, int size, String sortBy);
    AttendanceLog getAttendanceLogById(Long attendanceId);
    AttendanceLog updateAttendanceLogById(Long attendanceId, AttendanceLog attendanceLog);
    List<AttendanceLog> getAllAttendanceLog();
}