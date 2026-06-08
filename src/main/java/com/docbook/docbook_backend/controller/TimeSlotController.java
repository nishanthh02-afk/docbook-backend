package com.docbook.docbook_backend.controller;

import com.docbook.docbook_backend.dto.request.TimeSlotRequest;
import com.docbook.docbook_backend.dto.response.TimeSlotResponse;
import com.docbook.docbook_backend.service.TimeSlotService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class TimeSlotController {

    private final TimeSlotService timeSlotService;
    public TimeSlotController(TimeSlotService timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    //Method 2
    @GetMapping("/doctor/{doctorId}/date/{date}")
    public List<TimeSlotResponse> getSlotsByDoctorAndDate(@PathVariable Long doctorId, @PathVariable LocalDate date){
        return timeSlotService.getSlotsByDoctorAndDate(doctorId,date);
    }

    //Method 4
    @DeleteMapping("/{id}")
    public String deleteTimeSlot(@PathVariable Long id){
        return timeSlotService.deleteTimeSlot(id);
    }

    //Method 3
    @GetMapping("/available/doctor/{doctorId}/date/{date}")
    public List<TimeSlotResponse> getAvailableSlots(@PathVariable Long doctorId,@PathVariable LocalDate date){
        return timeSlotService.getAvailableSlots(doctorId,date);
    }

    //Method 1
    @PostMapping
    public TimeSlotResponse createSlot(@RequestBody TimeSlotRequest timeSlot){
        return timeSlotService.createSlot(timeSlot);
    }
}
