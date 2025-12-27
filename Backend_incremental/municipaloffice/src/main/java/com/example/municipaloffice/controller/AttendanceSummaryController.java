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

import com.example.municipaloffice.model.DailyAttendanceSummary;
import com.example.municipaloffice.service.AttendanceSummaryService;

@RestController
@RequestMapping("/api/attendance-summary")
public class AttendanceSummaryController {
    @Autowired
    public AttendanceSummaryService summaryService;

    @PostMapping
    public DailyAttendanceSummary savAttendanceSummary(@RequestBody DailyAttendanceSummary summary) {
        return summaryService.saveAttendanceSummary(summary);
    }

    @GetMapping("/page")
    public Page<DailyAttendanceSummary> getAllSummaryWithPage(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "summaryId") String sortBy) {
        return summaryService.getAllattendanceSummaryWithPage(page, size, sortBy);
    }

    @GetMapping("/{summaryId}")
    public DailyAttendanceSummary getSummaryById(@PathVariable Long summaryId) {
        return summaryService.getAttendanceStatusById(summaryId);
    }

    @PutMapping("/{summaryId}")
    public DailyAttendanceSummary updateSummary(@PathVariable Long summaryId, @RequestBody DailyAttendanceSummary summary) {
        return summaryService.updateAttendanceStatusById(summaryId, summary);
    }

    @GetMapping
    public List<DailyAttendanceSummary> getAllAttendanceSummary() {
        return summaryService.getAllAttendanceSummary();
    }
}
