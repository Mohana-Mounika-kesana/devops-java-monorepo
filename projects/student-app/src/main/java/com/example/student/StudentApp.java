package com.example.student;

public class StudentApp {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student(1, "Alex", "Java"));
        manager.addStudent(new Student(2, "Sam", "DevOps"));

        System.out.println("Student: " + manager.getStudent(1));
        manager.updateStudent(new Student(1, "Alex", "Maven"));
        System.out.println("All students: " + manager.listStudents());
        manager.deleteStudent(2);
        System.out.println("After deletion: " + manager.listStudents());
    }
}
