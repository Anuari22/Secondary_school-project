package com.school.api.controller;

import com.school.api.model.Course;
import com.school.api.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    public record CreateCourseRequest(String title, String description, int credits, Long teacherId) {}

    public record UpdateCourseRequest(String title, String description, int credits, Long teacherId) {}

    @GetMapping
    public ResponseEntity<?> getAllCourses(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {

        if (page != null && size != null) {
            return ResponseEntity.ok(courseService.getAllCourses(page, size));
        }
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody CreateCourseRequest request) {
        Course course = new Course();
        course.setTitle(request.title());
        course.setDescription(request.description());
        course.setCredits(request.credits());

        Course saved = courseService.createCourse(course, request.teacherId());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody UpdateCourseRequest request) {
        return courseService.getCourseById(id)
                .map(course -> {
                    course.setTitle(request.title());
                    course.setDescription(request.description());
                    course.setCredits(request.credits());
                    if (request.teacherId() != null) {
                        return ResponseEntity.ok(courseService.assignTeacher(id, request.teacherId()));
                    }
                    return ResponseEntity.ok(courseService.saveCourse(course));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        if (courseService.getCourseById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}