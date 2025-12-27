package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.municipaloffice.model.DailyAttendanceSummary;

public interface AttendanceSummaryService {
    
    DailyAttendanceSummary saveAttendanceSummary(DailyAttendanceSummary summary);
    Page<DailyAttendanceSummary> getAllattendanceSummaryWithPage(int page, int size, String sortBy);
    DailyAttendanceSummary getAttendanceStatusById(Long summaryId);
    DailyAttendanceSummary updateAttendanceStatusById(Long summaryId, DailyAttendanceSummary summary);
    List<DailyAttendanceSummary> getAllAttendanceSummary();
}
