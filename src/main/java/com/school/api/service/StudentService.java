package com.school.api.service;

import com.school.api.model.Student;
import com.school.api.repository.StudentRepository;
import com.school.api.specification.StudentSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // CREATE or UPDATE
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // READ ALL (GET)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Page<Student> getAllStudents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAll(pageable);
    }

    // READ ALL WITH FILTERS (GET)
    public List<Student> getFilteredStudents(Integer gradeLevel, String name, String email, Long courseId) {
        Specification<Student> spec = buildSpecification(gradeLevel, name, email, courseId);
        return studentRepository.findAll(spec);
    }

    public Page<Student> getFilteredStudents(Integer gradeLevel, String name, String email, Long courseId, int page, int size) {
        Specification<Student> spec = buildSpecification(gradeLevel, name, email, courseId);
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAll(spec, pageable);
    }

    private Specification<Student> buildSpecification(Integer gradeLevel, String name, String email, Long courseId) {
        Specification<Student> spec = null;

        Specification<Student> gradeSpec = StudentSpecification.hasGradeLevel(gradeLevel);
        if (gradeSpec != null) {
            spec = gradeSpec;
        }

        Specification<Student> nameSpec = StudentSpecification.nameContains(name);
        if (nameSpec != null) {
            spec = (spec == null) ? nameSpec : spec.and(nameSpec);
        }

        Specification<Student> emailSpec = StudentSpecification.emailContains(email);
        if (emailSpec != null) {
            spec = (spec == null) ? emailSpec : spec.and(emailSpec);
        }

        Specification<Student> courseSpec = StudentSpecification.enrolledInCourse(courseId);
        if (courseSpec != null) {
            spec = (spec == null) ? courseSpec : spec.and(courseSpec);
        }

        return spec;
    }

    // READ BY ID (GET)
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // DELETE
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}