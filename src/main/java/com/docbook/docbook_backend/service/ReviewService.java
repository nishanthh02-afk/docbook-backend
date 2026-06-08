package com.docbook.docbook_backend.service;

import com.docbook.docbook_backend.dto.request.ReviewRequest;
import com.docbook.docbook_backend.dto.response.ReviewResponse;
import com.docbook.docbook_backend.entity.Appointment;
import com.docbook.docbook_backend.entity.Doctor;
import com.docbook.docbook_backend.entity.Review;
import com.docbook.docbook_backend.entity.User;
import com.docbook.docbook_backend.enums.AppointmentStatus;
import com.docbook.docbook_backend.repository.AppointmentRepository;
import com.docbook.docbook_backend.repository.DoctorRepository;
import com.docbook.docbook_backend.repository.ReviewRepository;
import com.docbook.docbook_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    private ReviewResponse convertToResponse(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getPatient().getName(),
                review.getDoctor().getUser().getName(),
                review.getRating(),
                review.getComment()
        );
    }

    public ReviewResponse writeReview(ReviewRequest request) {
        User patient = userRepository.findById(request.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (appointment.getStatus() != AppointmentStatus.COMPLETED) {
            throw new RuntimeException("Can only review completed appointments");
        }

        reviewRepository.findByPatientAndAppointment(patient, appointment)
                .ifPresent(r -> { throw new RuntimeException("Already reviewed this appointment"); });

        Review review = new Review();
        review.setPatient(patient);
        review.setDoctor(doctor);
        review.setAppointment(appointment);
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        reviewRepository.save(review);
        return convertToResponse(review);
    }

    public List<ReviewResponse> getDoctorReviews(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return reviewRepository.findByDoctor(doctor)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
}