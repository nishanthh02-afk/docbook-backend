package com.docbook.docbook_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DoctorResponse {
    private Long id;
    private String name;
    private String email;
    private String speciality;
    private String qualification;
    private Integer experienceYears;
    private String bio;
    private Double consultationFee;
    private Boolean isApproved;
}