package com.docbook.docbook_backend.controller;

import com.docbook.docbook_backend.dto.request.DoctorRequest;
import com.docbook.docbook_backend.dto.response.DoctorResponse;
import com.docbook.docbook_backend.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping("/profile")
    public DoctorResponse createProfile(@RequestBody DoctorRequest request,
                                        @RequestParam Long userId) {
        return doctorService.createProfile(request, userId);
    }

    @PutMapping("/approve/{id}")
    public DoctorResponse approveDoctor(@PathVariable Long id) {
        return doctorService.approveDoctor(id);
    }

    @GetMapping
    public List<DoctorResponse> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/search")
    public List<DoctorResponse> getDoctorsBySpeciality(@RequestParam String speciality) {
        return doctorService.getDoctorsBySpeciality(speciality);
    }

    @GetMapping("/{id}")
    public DoctorResponse getDoctorById(@PathVariable Long id) {
        return doctorService.getDoctorById(id);
    }
}