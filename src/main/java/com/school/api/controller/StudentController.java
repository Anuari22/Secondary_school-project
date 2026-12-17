package com.school.api.controller;

import com.school.api.model.Student;
import com.school.api.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Students", description = "Operations for managing students")
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // GET: Retrieve all students
    @Operation(
            summary = "Get all students",
            description = "Retrieves all students with optional filtering by gradeLevel, name, email, or courseId, and optional pagination"
    )
    @GetMapping
    public ResponseEntity<?> getAllStudents(
            @RequestParam(required = false) Integer gradeLevel,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {

        boolean hasFilters = gradeLevel != null
                || (name != null && !name.isBlank())
                || (email != null && !email.isBlank())
                || courseId != null;

        if (hasFilters) {
            if (page != null && size != null) {
                return ResponseEntity.ok(studentService.getFilteredStudents(gradeLevel, name, email, courseId, page, size));
            }
            return ResponseEntity.ok(studentService.getFilteredStudents(gradeLevel, name, email, courseId));
        }

        if (page != null && size != null) {
            return ResponseEntity.ok(studentService.getAllStudents(page, size));
        }
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // POST: Create a new student
    @PostMapping
    public Student createStudent(@Valid @RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // PUT: Update an existing student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        return studentService.getStudentById(id)
                .map(student -> {
                    student.setFirstName(studentDetails.getFirstName());
                    student.setLastName(studentDetails.getLastName());
                    student.setEmail(studentDetails.getEmail());
                    student.setGradeLevel(studentDetails.getGradeLevel());
                    return ResponseEntity.ok(studentService.saveStudent(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Remove a student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (studentService.getStudentById(id).isPresent()) {
            studentService.deleteStudent(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}