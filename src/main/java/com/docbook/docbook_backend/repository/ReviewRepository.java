package com.docbook.docbook_backend.repository;

import com.docbook.docbook_backend.entity.Appointment;
import com.docbook.docbook_backend.entity.Doctor;
import com.docbook.docbook_backend.entity.Review;
import com.docbook.docbook_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByDoctor(Doctor doctor);
    Optional<Review> findByPatientAndAppointment(User patient, Appointment appointment);
}