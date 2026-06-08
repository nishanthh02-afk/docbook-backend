package com.docbook.docbook_backend.controller;

import com.docbook.docbook_backend.dto.request.AppointmentRequest;
import com.docbook.docbook_backend.dto.response.AppointmentResponse;
import com.docbook.docbook_backend.enums.AppointmentStatus;
import com.docbook.docbook_backend.service.AppointmentService;
import lombok.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor

public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public AppointmentResponse bookAppointment(@RequestBody AppointmentRequest request){
        return appointmentService.bookAppointment(request);
    }

    @GetMapping("/patient/{patientId}")
    public List<AppointmentResponse> getPatientAppointments(@PathVariable Long patientId){
        return appointmentService.getPatientAppointments(patientId);
    }

    @GetMapping("/doctors/{doctorId}")
    public List<AppointmentResponse> getDoctorAppointments(@PathVariable Long doctorId){
        return appointmentService.getDoctorAppointments(doctorId);
    }

    @PutMapping("/{id}/cancel")
    public AppointmentResponse cancelAppointment(@PathVariable Long id){
        return appointmentService.cancelAppointment(id);
    }

    @PutMapping("/{id}/status")
    public AppointmentResponse updateAppointmentStatus(@PathVariable Long id, @RequestParam AppointmentStatus status){
        return appointmentService.updateAppointmentStatus(id,status);
    }
}
