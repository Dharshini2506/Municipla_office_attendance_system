package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.municipaloffice.exception.RecordNotFoundException;
import com.example.municipaloffice.model.AttendanceRecord;
import com.example.municipaloffice.repository.AttendanceRecordRepo;

@Service
public class AttendanceRecordServiceImpl implements AttendanceRecordService{
    
    @Autowired 
    public AttendanceRecordRepo attendanceRecordRepo;

    public AttendanceRecord saveAttendanceRecord(AttendanceRecord record) {
        return attendanceRecordRepo.save(record);
    }

    public Page<AttendanceRecord> getAllAttendanceRecordsWithPage(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return attendanceRecordRepo.findAll(pageable);
    }

    public AttendanceRecord getAttendanceRecordsById(Long id) {
        return attendanceRecordRepo.findById(id)
        .orElseThrow(() -> new RecordNotFoundException("Attendance Record with id "+id+" is not found"));
    }

    public AttendanceRecord updateAttendanceRecordsById(Long id, AttendanceRecord record) {
        AttendanceRecord updateAttendanceRecord = attendanceRecordRepo.findById(id)
        .orElseThrow(() -> new RecordNotFoundException("Attendance Record with id "+id+" is not found"));

        updateAttendanceRecord.setAttendanceRecordId(record.getAttendanceRecordId());
        updateAttendanceRecord.setEmployeeCode(record.getEmployeeCode());
        updateAttendanceRecord.setDate(record.getDate());
        updateAttendanceRecord.setStatus(record.getStatus());
        return attendanceRecordRepo.save(updateAttendanceRecord);
    }

    public List<AttendanceRecord> getAllAttendanceRecords() {
        return attendanceRecordRepo.findAll();
    }
}
