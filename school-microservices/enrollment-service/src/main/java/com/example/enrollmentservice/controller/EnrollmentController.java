
package com.example.enrollmentservice.controller;

import com.example.enrollmentservice.dto.EnrollmentDto;
import com.example.enrollmentservice.dto.EnrollmentResponseDto;
import com.example.enrollmentservice.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/enroll/{studentId}/{courseId}")
    public ResponseEntity<EnrollmentDto> enroll(@PathVariable Long studentId, @PathVariable Long courseId) {
        EnrollmentDto dto = enrollmentService.enroll(studentId, courseId);
        return ResponseEntity.created(URI.create("/enroll/" + dto.getId())).body(dto);
    }

    @GetMapping("/enrollments/{studentId}")
    public ResponseEntity<EnrollmentResponseDto> getEnrollments(@PathVariable Long studentId) {
        return ResponseEntity.ok(enrollmentService.getEnrollments(studentId));
    }
}
