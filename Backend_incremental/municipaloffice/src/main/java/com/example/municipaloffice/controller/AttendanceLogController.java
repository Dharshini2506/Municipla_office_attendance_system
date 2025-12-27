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

import com.example.municipaloffice.model.AttendanceLog;
import com.example.municipaloffice.service.AttendanceLogService;

@RestController
@RequestMapping("/api/attendancelogs")
public class AttendanceLogController {
    @Autowired
    public AttendanceLogService logService;

    @PostMapping 
    public AttendanceLog saveAttendanceLog(@RequestBody AttendanceLog attendance) {
        return logService.saveAttendanceLog(attendance);
    }

    @GetMapping("/page")
    public Page<AttendanceLog> getAllAttendanceLogsWithPage(
        @RequestParam(defaultValue = "0") int page, 
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "attendanceId") String sortBy)
    {
        return logService.getAllAttendanceLogsWithPage(page, size, sortBy);
    }

    @GetMapping("/{attendanceId}")
    public AttendanceLog getAttendanceLogById(@PathVariable Long attendanceId) {
        return logService.getAttendanceLogById(attendanceId);
    }

    @PutMapping("/{attendanceId}")
    public AttendanceLog updateAttendanceLog(@PathVariable Long attendanceId, @RequestBody AttendanceLog log) {
        return logService.updateAttendanceLogById(attendanceId, log);
    }

    @GetMapping
    public List<AttendanceLog> getAllAttendanceLog() {
        return logService.getAllAttendanceLog();
    }
}
