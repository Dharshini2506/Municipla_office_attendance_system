package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.municipaloffice.exception.SummaryNotFoundException;
import com.example.municipaloffice.model.DailyAttendanceSummary;
import com.example.municipaloffice.repository.AttendanceSummaryRepo;

@Service
public class AttendanceSummaryServiceImpl implements AttendanceSummaryService{
    @Autowired
    private AttendanceSummaryRepo summaryRepo;

    public DailyAttendanceSummary saveAttendanceSummary(DailyAttendanceSummary summary) {
        return summaryRepo.save(summary);
    }

    public Page<DailyAttendanceSummary> getAllattendanceSummaryWithPage(int page, int size, String sortBy){
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return summaryRepo.findAll(pageable);
    }

    public DailyAttendanceSummary getAttendanceStatusById(Long id) {
        return summaryRepo.findById(id)
        .orElseThrow(() -> new SummaryNotFoundException("Summary with id "+id+" is not found"));
    }

    public DailyAttendanceSummary updateAttendanceStatusById(Long id, DailyAttendanceSummary updatedSummary) {
        DailyAttendanceSummary summary = summaryRepo.findById(id)
        .orElseThrow(() -> new SummaryNotFoundException("Summary with id "+id+" is not found"));

        summary.setEmployeeCode(updatedSummary.getEmployeeCode());
        summary.setDate(updatedSummary.getDate());
        summary.setStatus(updatedSummary.getStatus());
        return summaryRepo.save(summary);
    }

    public List<DailyAttendanceSummary> getAllAttendanceSummary() {
        return summaryRepo.findAll();
    }
}
