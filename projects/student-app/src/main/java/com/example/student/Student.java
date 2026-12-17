package com.example.student;

import java.util.Objects;

public record Student(int id, String name, String course) {
    public Student {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive");
        }
        Objects.requireNonNull(name, "Student name is required");
        Objects.requireNonNull(course, "Student course is required");
        if (name.isBlank() || course.isBlank()) {
            throw new IllegalArgumentException("Student name and course cannot be blank");
        }
    }
}
