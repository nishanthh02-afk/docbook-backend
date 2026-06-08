package com.docbook.docbook_backend.repository;

import com.docbook.docbook_backend.entity.Appointment;
import com.docbook.docbook_backend.entity.Doctor;
import com.docbook.docbook_backend.entity.User;
import com.docbook.docbook_backend.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatient(User patient);
    List<Appointment> findByDoctor(Doctor doctor);
    List<Appointment> findByPatientAndStatus(User patient, AppointmentStatus status);
    List<Appointment> findByDoctorAndStatus(Doctor doctor, AppointmentStatus status);
}