package com.docbook.docbook_backend.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ReviewRequest {

    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private Integer rating;
    private String comment;

}
