package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.municipaloffice.model.AttendanceRecord;

public interface AttendanceRecordService {
    
    AttendanceRecord saveAttendanceRecord(AttendanceRecord record);
    Page<AttendanceRecord> getAllAttendanceRecordsWithPage(int page, int size, String sortBy);
    AttendanceRecord getAttendanceRecordsById(Long id);
    AttendanceRecord updateAttendanceRecordsById(Long id, AttendanceRecord record);
    List<AttendanceRecord> getAllAttendanceRecords();
}
