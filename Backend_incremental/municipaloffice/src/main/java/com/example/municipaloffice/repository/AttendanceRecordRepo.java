package com.example.municipaloffice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.municipaloffice.model.AttendanceRecord;

@Repository
public interface AttendanceRecordRepo extends JpaRepository<AttendanceRecord, Long> {
    
}
