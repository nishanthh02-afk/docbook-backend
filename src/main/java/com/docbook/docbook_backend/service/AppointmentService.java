package com.docbook.docbook_backend.service;

import com.docbook.docbook_backend.dto.request.AppointmentRequest;
import com.docbook.docbook_backend.dto.response.AppointmentResponse;
import com.docbook.docbook_backend.entity.Appointment;
import com.docbook.docbook_backend.entity.Doctor;
import com.docbook.docbook_backend.entity.TimeSlot;
import com.docbook.docbook_backend.entity.User;
import com.docbook.docbook_backend.enums.AppointmentStatus;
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
public class AppointmentService {


    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final EmailService emailService;


    private AppointmentResponse convertToResponse( Appointment appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getPatient().getName(),
                appointment.getDoctor().getUser().getName(),
                appointment.getSlot().getSlotDate(),
                appointment.getSlot().getStartTime(),
                appointment.getSlot().getEndTime(),
                appointment.getStatus(),
                appointment.getReason(),
                appointment.getNotes(),
                appointment.getCreatedAt()
        );
    }

    public AppointmentResponse bookAppointment(AppointmentRequest request) {

        User user=userRepository.findById(request.getPatientId())
                .orElseThrow(()->new RuntimeException("User not found"));

        Doctor doctor=doctorRepository.findById(request.getDoctorId())
                .orElseThrow(()->new RuntimeException("Doctor not found"));

        TimeSlot slot=timeSlotRepository.findById(request.getSlotId())
                .orElseThrow(()-> new RuntimeException("Slot not available"));

        if(slot.getIsBooked()){
            throw new RuntimeException("Slot already booked");
        }

        slot.setIsBooked(true);
        timeSlotRepository.save(slot);

        Appointment appointment = new Appointment();
        appointment.setPatient(user);
        appointment.setDoctor(doctor);
        appointment.setSlot(slot);
        appointment.setStatus(AppointmentStatus.PENDING);
        appointment.setReason(request.getReason());

        appointmentRepository.save(appointment);
        emailService.sendBookingConfirmation(
                user.getEmail(),
                user.getName(),
                doctor.getUser().getName(),
                slot.getSlotDate().toString(),
                slot.getStartTime().toString()
        );

        return convertToResponse(appointment);


    }

    public List<AppointmentResponse> getPatientAppointments(Long patientId) {

        User patient = userRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return appointmentRepository.findByPatient(patient)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<AppointmentResponse> getDoctorAppointments(Long doctortId) {
        Doctor doctor=doctorRepository.findById(doctortId)
                .orElseThrow(()-> new RuntimeException("Doctor not found"));
        return appointmentRepository.findByDoctor(doctor)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }


    public AppointmentResponse cancelAppointment(Long id) {

        Appointment appointment=appointmentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Appointment not scheduled"));
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointment.getSlot().setIsBooked(false);
        timeSlotRepository.save(appointment.getSlot());
        appointmentRepository.save(appointment);
        emailService.sendCancellationEmail(
                appointment.getPatient().getEmail(),
                appointment.getPatient().getName(),
                appointment.getDoctor().getUser().getName()
        );
        return convertToResponse(appointment);

    }

    public AppointmentResponse updateAppointmentStatus(Long id, AppointmentStatus status) {

        Appointment appointment=appointmentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Appointment not found"));
        appointment.setStatus(status);
        appointmentRepository.save(appointment);
        return convertToResponse(appointment);
    }
}
