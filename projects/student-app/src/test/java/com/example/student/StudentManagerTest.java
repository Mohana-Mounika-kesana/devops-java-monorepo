package com.example.student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class StudentManagerTest {
    private final StudentManager manager = new StudentManager();

    @Test
    void addsViewsAndListsStudents() {
        Student first = new Student(1, "Alex", "Java");
        Student second = new Student(2, "Sam", "DevOps");
        manager.addStudent(first);
        manager.addStudent(second);
        assertEquals(first, manager.getStudent(1));
        assertEquals(List.of(first, second), manager.listStudents());
    }

    @Test
    void updatesStudent() {
        manager.addStudent(new Student(1, "Alex", "Java"));
        Student updated = new Student(1, "Alex Smith", "Maven");
        manager.updateStudent(updated);
        assertEquals(updated, manager.getStudent(1));
    }

    @Test
    void deletesStudent() {
        manager.addStudent(new Student(1, "Alex", "Java"));
        manager.deleteStudent(1);
        assertEquals(List.of(), manager.listStudents());
        assertThrows(IllegalArgumentException.class, () -> manager.getStudent(1));
    }

    @Test
    void rejectsDuplicateAndMissingStudents() {
        Student student = new Student(1, "Alex", "Java");
        manager.addStudent(student);
        assertThrows(IllegalArgumentException.class, () -> manager.addStudent(new Student(1, "Sam", "DevOps")));
        assertThrows(IllegalArgumentException.class, () -> manager.getStudent(2));
        assertThrows(IllegalArgumentException.class, () -> manager.updateStudent(new Student(2, "Sam", "DevOps")));
        assertThrows(IllegalArgumentException.class, () -> manager.deleteStudent(2));
        assertEquals(List.of(student), manager.listStudents());
    }

    @Test
    void rejectsInvalidStudents() {
        assertThrows(IllegalArgumentException.class, () -> new Student(0, "Alex", "Java"));
        assertThrows(IllegalArgumentException.class, () -> new Student(1, " ", "Java"));
        assertThrows(IllegalArgumentException.class, () -> new Student(1, "Alex", ""));
        assertThrows(NullPointerException.class, () -> new Student(1, null, "Java"));
        assertThrows(NullPointerException.class, () -> new Student(1, "Alex", null));
        assertThrows(NullPointerException.class, () -> manager.addStudent(null));
        assertThrows(NullPointerException.class, () -> manager.updateStudent(null));
    }
}
