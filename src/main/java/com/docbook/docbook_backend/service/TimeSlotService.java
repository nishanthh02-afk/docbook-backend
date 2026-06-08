package com.docbook.docbook_backend.service;

import com.docbook.docbook_backend.dto.request.TimeSlotRequest;
import com.docbook.docbook_backend.dto.response.DoctorResponse;
import com.docbook.docbook_backend.dto.response.TimeSlotResponse;
import com.docbook.docbook_backend.entity.Doctor;
import com.docbook.docbook_backend.entity.TimeSlot;
import com.docbook.docbook_backend.exception.ResourceNotFoundException;
import com.docbook.docbook_backend.repository.DoctorRepository;
import com.docbook.docbook_backend.repository.TimeSlotRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TimeSlotService {

    private final TimeSlotRepository timeSlotRepository;
    private final DoctorRepository doctorRepository;

    public TimeSlotService(TimeSlotRepository timeSlotRepository, DoctorRepository doctorRepository) {
        this.timeSlotRepository = timeSlotRepository;
        this.doctorRepository = doctorRepository;
    }


    public List<TimeSlotResponse> getSlotsByDoctorAndDate(Long doctorId, LocalDate date) {

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(()->new ResourceNotFoundException("Doctor not found with id:"+doctorId));
        return timeSlotRepository.findByDoctorAndSlotDate(doctor,date)
                    .stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());

    }

    public String deleteTimeSlot(Long id) {

        TimeSlot timeSlot=timeSlotRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("No timeslot found"));
        if(timeSlot.getIsBooked()==true){
            throw new RuntimeException("Cannot delete booked slot");
        }
        timeSlotRepository.deleteById(id);
        return "Slot deleted successfully";

    }

    public List<TimeSlotResponse> getAvailableSlots(Long doctorId, LocalDate date){

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(()->new ResourceNotFoundException("Doctor not found with id:"+doctorId));
        return timeSlotRepository.findByDoctorAndSlotDateAndIsBooked(doctor,date,false)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public TimeSlotResponse createSlot(TimeSlotRequest request) {

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + request.getDoctorId()));

        if (request.getStartTime().isAfter(request.getEndTime())) {
            throw new RuntimeException("Start time must be before end time");
        }

        TimeSlot timeSlot = TimeSlot.builder()
                .doctor(doctor)
                .slotDate(request.getSlotDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .isBooked(false)
                .build();

        timeSlotRepository.save(timeSlot);
        return convertToResponse(timeSlot);
    }


    private TimeSlotResponse convertToResponse(TimeSlot timeSlot) {
        return new TimeSlotResponse(
                timeSlot.getId(),
                timeSlot.getDoctor().getId(),
                timeSlot.getDoctor().getUser().getName(),
                timeSlot.getSlotDate(),
                timeSlot.getStartTime(),
                timeSlot.getEndTime(),
                timeSlot.getIsBooked()
        );
    }



}
