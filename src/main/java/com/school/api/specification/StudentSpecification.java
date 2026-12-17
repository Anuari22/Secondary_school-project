package com.school.api.specification;

import com.school.api.model.Student;
import org.springframework.data.jpa.domain.Specification;

public class StudentSpecification {

    public static Specification<Student> hasGradeLevel(Integer gradeLevel) {
        return (root, query, cb) -> {
            if (gradeLevel == null) {
                return null;
            }
            return cb.equal(root.get("gradeLevel"), gradeLevel);
        };
    }

    public static Specification<Student> nameContains(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isBlank()) {
                return null;
            }
            String pattern = "%" + name.trim().toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("firstName")), pattern),
                    cb.like(cb.lower(root.get("lastName")), pattern)
            );
        };
    }

    public static Specification<Student> emailContains(String email) {
        return (root, query, cb) -> {
            if (email == null || email.isBlank()) {
                return null;
            }
            String pattern = "%" + email.trim().toLowerCase() + "%";
            return cb.like(cb.lower(root.get("email")), pattern);
        };
    }

    public static Specification<Student> enrolledInCourse(Long courseId) {
        return (root, query, cb) -> {
            if (courseId == null) {
                return null;
            }
            if (query != null) {
                query.distinct(true);
            }
            var enrollmentJoin = root.join("enrollments");
            var courseJoin = enrollmentJoin.join("course");
            return cb.equal(courseJoin.get("id"), courseId);
        };
    }
}