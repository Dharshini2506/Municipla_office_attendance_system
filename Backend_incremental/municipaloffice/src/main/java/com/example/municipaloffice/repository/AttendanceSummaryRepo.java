package com.example.municipaloffice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.municipaloffice.model.DailyAttendanceSummary;

@Repository
public interface AttendanceSummaryRepo extends JpaRepository<DailyAttendanceSummary, Long>{
    
}
