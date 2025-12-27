package com.example.municipaloffice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.municipaloffice.model.AttendanceLog;

@Repository
public interface AttendanceLogRepo extends JpaRepository<AttendanceLog, Long>{
    
}
