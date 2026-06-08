package com.docbook.docbook_backend.repository;

import com.docbook.docbook_backend.entity.Doctor;
import com.docbook.docbook_backend.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlot,Long> {

    List<TimeSlot> findByDoctorAndSlotDate(Doctor doctor, LocalDate slotDate);
    List<TimeSlot> findByDoctorAndSlotDateAndIsBooked(Doctor doctor, LocalDate slotDate, Boolean isBooked);
    void deleteByDoctor(Doctor doctor);
}
