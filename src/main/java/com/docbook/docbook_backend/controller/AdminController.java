package com.docbook.docbook_backend.controller;

import com.docbook.docbook_backend.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public List<?> getAllUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/doctors")
    public List<?> getAllDoctors() {
        return adminService.getAllDoctors();
    }

    @PutMapping("/doctors/{id}/approve")
    public String approveDoctor(@PathVariable Long id) {
        return adminService.approveDoctor(id);
    }

    @DeleteMapping("/doctors/{id}")
    public String removeDoctor(@PathVariable Long id) {
        return adminService.removeDoctor(id);
    }

    @GetMapping("/appointments")
    public List<?> getAllAppointments() {
        return adminService.getAllAppointments();
    }
}