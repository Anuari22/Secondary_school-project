package com.school.api.controller;

import com.school.api.model.Enrollment;
import com.school.api.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    public record EnrollRequest(Long studentId, Long courseId, Double mark) {}

    public record MarkUpdateRequest(Double mark) {}

    @PostMapping
    public ResponseEntity<Enrollment> enrollStudent(@RequestBody EnrollRequest request) {
        Enrollment created = enrollmentService.enrollStudent(
                request.studentId(),
                request.courseId(),
                request.mark()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/student/{studentId}")
    public List<Enrollment> getEnrollmentsByStudent(@PathVariable Long studentId) {
        return enrollmentService.getEnrollmentsByStudent(studentId);
    }

    @GetMapping("/course/{courseId}")
    public List<Enrollment> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return enrollmentService.getEnrollmentsByCourse(courseId);
    }

    @PatchMapping("/{enrollmentId}/mark")
    public Enrollment updateMark(@PathVariable Long enrollmentId, @RequestBody MarkUpdateRequest request) {
        return enrollmentService.updateMark(enrollmentId, request.mark());
    }

    @DeleteMapping("/{enrollmentId}")
    public ResponseEntity<Void> unenrollStudent(@PathVariable Long enrollmentId) {
        enrollmentService.unenrollStudent(enrollmentId);
        return ResponseEntity.noContent().build();
    }
}