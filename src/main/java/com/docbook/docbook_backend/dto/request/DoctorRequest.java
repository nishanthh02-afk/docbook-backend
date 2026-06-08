package com.docbook.docbook_backend.dto.request;

import lombok.Data;

@Data
public class DoctorRequest {
    private String speciality;
    private String qualification;
    private Integer experienceYears;
    private String bio;
    private Double consultationFee;
}