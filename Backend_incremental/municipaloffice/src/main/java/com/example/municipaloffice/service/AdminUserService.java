package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.municipaloffice.model.AdminUser;

public interface AdminUserService {
    
    AdminUser saveUser(AdminUser user);
    Page<AdminUser> getAllUsersWithPage(int page, int size, String sortBy);
    AdminUser getUsersById(Long id);
    AdminUser updateUsersById(Long id, AdminUser user);
    List<AdminUser> getAllUsers();
}
