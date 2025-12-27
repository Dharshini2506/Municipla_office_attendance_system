package com.example.municipaloffice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.municipaloffice.exception.UserNotFoundException;
import com.example.municipaloffice.model.AdminUser;
import com.example.municipaloffice.repository.AdminUserRepo;

@Service
public class AdminUserServiceImpl implements AdminUserService{
    
    @Autowired 
    public AdminUserRepo adminUserRepo;

    public AdminUser saveUser(AdminUser user) {
        return adminUserRepo.save(user);
    }

    public Page<AdminUser> getAllUsersWithPage(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return adminUserRepo.findAll(pageable);
    }

    public AdminUser getUsersById(Long id) {
        return adminUserRepo.findById(id)
        .orElseThrow(() -> new UserNotFoundException("User with id "+id+" is not found"));
    }

    public AdminUser updateUsersById(Long id, AdminUser user) {
        AdminUser updateUser = adminUserRepo.findById(id)
        .orElseThrow(() -> new UserNotFoundException("User with id "+id+" is not found"));

        updateUser.setUsername(user.getUsername());
        updateUser.setPassword(user.getPassword());
        return adminUserRepo.save(updateUser);
    }

    public List<AdminUser> getAllUsers() {
        return adminUserRepo.findAll();
    }
}
