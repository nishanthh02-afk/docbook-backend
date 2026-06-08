package com.docbook.docbook_backend.service;

import com.docbook.docbook_backend.dto.request.DoctorRequest;
import com.docbook.docbook_backend.dto.response.DoctorResponse;
import com.docbook.docbook_backend.entity.Doctor;
import com.docbook.docbook_backend.entity.User;
import com.docbook.docbook_backend.repository.DoctorRepository;
import com.docbook.docbook_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public DoctorResponse createProfile(DoctorRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Doctor doctor = new Doctor();
        doctor.setUser(user);
        doctor.setSpeciality(request.getSpeciality());
        doctor.setQualification(request.getQualification());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setBio(request.getBio());
        doctor.setConsultationFee(request.getConsultationFee());
        doctor.setIsApproved(false);

        doctorRepository.save(doctor);
        return convertToResponse(doctor);
    }

    public DoctorResponse approveDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        doctor.setIsApproved(true);
        doctorRepository.save(doctor);
        return convertToResponse(doctor);
    }

    public List<DoctorResponse> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<DoctorResponse> getDoctorsBySpeciality(String speciality) {
        return doctorRepository.findBySpeciality(speciality)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public DoctorResponse getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return convertToResponse(doctor);
    }

    private DoctorResponse convertToResponse(Doctor doctor) {
        return new DoctorResponse(
                doctor.getId(),
                doctor.getUser().getName(),
                doctor.getUser().getEmail(),
                doctor.getSpeciality(),
                doctor.getQualification(),
                doctor.getExperienceYears(),
                doctor.getBio(),
                doctor.getConsultationFee(),
                doctor.getIsApproved()
        );
    }
}