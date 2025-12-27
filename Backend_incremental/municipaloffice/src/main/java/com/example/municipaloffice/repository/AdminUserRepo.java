package com.example.municipaloffice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.municipaloffice.model.AdminUser;

@Repository
public interface AdminUserRepo extends JpaRepository<AdminUser, Long>{
    Optional<AdminUser> findByUsername(String username);
    
}
