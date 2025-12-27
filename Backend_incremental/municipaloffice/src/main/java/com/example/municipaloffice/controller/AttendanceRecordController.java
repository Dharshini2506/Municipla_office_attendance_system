package com.example.municipaloffice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.municipaloffice.model.AttendanceRecord;
import com.example.municipaloffice.service.AttendanceRecordService;

@RestController
@RequestMapping("/api/attendance-records")
public class AttendanceRecordController {
    @Autowired
    public AttendanceRecordService attendanceRecordService;

    @PostMapping
    public AttendanceRecord saveRecord(@RequestBody AttendanceRecord record) {
        return attendanceRecordService.saveAttendanceRecord(record);
    }

    @GetMapping("/page")
    public Page<AttendanceRecord> getAllRecordsWithPage(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "employeeId") String sortBy
    ) {
        return attendanceRecordService.getAllAttendanceRecordsWithPage(page, size, sortBy);
    }

    @GetMapping("/{id}")
    public AttendanceRecord getRecordsById(@PathVariable Long id) {
        return attendanceRecordService.getAttendanceRecordsById(id);
    }

    @PutMapping("/{employeeId}")
    public AttendanceRecord updateRecords(@PathVariable Long id, @RequestBody AttendanceRecord record) {
        return attendanceRecordService.updateAttendanceRecordsById(id, record);
    }

    @GetMapping
    public List<AttendanceRecord> getAllRecords() {
        return attendanceRecordService.getAllAttendanceRecords();
    }
}
