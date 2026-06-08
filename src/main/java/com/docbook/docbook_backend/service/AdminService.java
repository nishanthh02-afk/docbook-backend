package com.docbook.docbook_backend.service;

import com.docbook.docbook_backend.dto.response.AppointmentResponse;
import com.docbook.docbook_backend.dto.response.DoctorResponse;
import com.docbook.docbook_backend.entity.Doctor;
import com.docbook.docbook_backend.entity.User;
import com.docbook.docbook_backend.repository.AppointmentRepository;
import com.docbook.docbook_backend.repository.DoctorRepository;
import com.docbook.docbook_backend.repository.TimeSlotRepository;
import com.docbook.docbook_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final TimeSlotRepository timeSlotRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public String approveDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        doctor.setIsApproved(true);
        doctorRepository.save(doctor);
        return "Doctor approved successfully";
    }

    public String removeDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        timeSlotRepository.deleteByDoctor(doctor);
        doctorRepository.delete(doctor);
        return "Doctor removed successfully";
    }

    public List<?> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}