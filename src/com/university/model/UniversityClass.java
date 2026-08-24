package com.university.model;

import java.util.ArrayList;
import java.util.List;

public class UniversityClass {
    private String className;
    private String assignedClassroom;
    private Teacher teacher;
    private List<Student> students;

    public UniversityClass(String className, String assignedClassroom, Teacher teacher) {
        this.className = className;
        this.assignedClassroom = assignedClassroom;
        this.teacher = teacher;
        this.students = new ArrayList<>();
    }

    public String getClassName() {
        return className;
    }

    public String getAssignedClassroom() {
        return assignedClassroom;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }

    @Override
    public String toString() {
        return "Class Name: " + className + " | Classroom: " + assignedClassroom + " | Teacher: " + teacher.getName();
    }
}
