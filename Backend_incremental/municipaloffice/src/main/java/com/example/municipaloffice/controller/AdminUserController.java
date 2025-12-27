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

import com.example.municipaloffice.model.AdminUser;
import com.example.municipaloffice.service.AdminUserService;

@RestController
@RequestMapping("/api/admin")
public class AdminUserController {
    @Autowired
    public AdminUserService adminUserService;

    @PostMapping
    public AdminUser saveUser(@RequestBody AdminUser user) {
        return adminUserService.saveUser(user);
    }

    @GetMapping("/page")
    public Page<AdminUser> getAllUSersWithPage(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "employeeId") String sortBy
    ) {
        return adminUserService.getAllUsersWithPage(page, size, sortBy);
    }

    @GetMapping("/{id}")
    public AdminUser getUsersById(@PathVariable Long id) {
        return adminUserService.getUsersById(id);
    }

    @PutMapping("/{employeeId}")
    public AdminUser updateUsers(@PathVariable Long id, @RequestBody AdminUser user) {
        return adminUserService.updateUsersById(id, user);
    }

    @GetMapping
    public List<AdminUser> getAllUsers() {
        return adminUserService.getAllUsers();
    }
}
