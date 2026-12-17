package com.example.student;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class StudentManager {
    private final Map<Integer, Student> students = new LinkedHashMap<>();

    public void addStudent(Student student) {
        Objects.requireNonNull(student, "Student is required");
        if (students.putIfAbsent(student.id(), student) != null) {
            throw new IllegalArgumentException("Student ID already exists: " + student.id());
        }
    }

    public Student getStudent(int id) {
        Student student = students.get(id);
        if (student == null) {
            throw new IllegalArgumentException("Student ID not found: " + id);
        }
        return student;
    }

    public void updateStudent(Student student) {
        Objects.requireNonNull(student, "Student is required");
        getStudent(student.id());
        students.put(student.id(), student);
    }

    public void deleteStudent(int id) {
        if (students.remove(id) == null) {
            throw new IllegalArgumentException("Student ID not found: " + id);
        }
    }

    public List<Student> listStudents() {
        return List.copyOf(students.values());
    }
}
