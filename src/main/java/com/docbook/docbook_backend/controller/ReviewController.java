package com.docbook.docbook_backend.controller;

import com.docbook.docbook_backend.dto.request.ReviewRequest;
import com.docbook.docbook_backend.dto.response.ReviewResponse;
import com.docbook.docbook_backend.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    @PreAuthorize("hasRole('PATIENT')")
    public ReviewResponse writeReview(@RequestBody ReviewRequest request) {
        return reviewService.writeReview(request);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<ReviewResponse> getDoctorReviews(@PathVariable Long doctorId) {
        return reviewService.getDoctorReviews(doctorId);
    }
}