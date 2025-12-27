package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.municipaloffice.exception.AttendanceNotFoundException;
import com.example.municipaloffice.model.AttendanceLog;
import com.example.municipaloffice.repository.AttendanceLogRepo;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService{
    
    @Autowired 
    public AttendanceLogRepo attendanceLogRepo;

    public AttendanceLog saveAttendanceLog(AttendanceLog attendance) {
        return attendanceLogRepo.save(attendance);
    }

    public Page<AttendanceLog> getAllAttendanceLogsWithPage(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return attendanceLogRepo.findAll(pageable);
    }

    public AttendanceLog getAttendanceLogById(Long attendanceId) {
        return attendanceLogRepo.findById(attendanceId)
        .orElseThrow(() -> new AttendanceNotFoundException("Attendance with id "+attendanceId+" is not found"));
    }

    public AttendanceLog updateAttendanceLogById(Long attendanceId, AttendanceLog attendanceLog) {
        AttendanceLog updateAttendanceLog = attendanceLogRepo.findById(attendanceId)
        .orElseThrow(() -> new AttendanceNotFoundException("Attendance with id "+attendanceId+" is not found"));

        updateAttendanceLog.setCheckOutTime(attendanceLog.getCheckOutTime());
        return attendanceLogRepo.save(updateAttendanceLog);
    }

    public List<AttendanceLog> getAllAttendanceLog() {
        return attendanceLogRepo.findAll();
    }
}
