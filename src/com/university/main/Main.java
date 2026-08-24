package com.university.main;

import com.university.model.*;
import java.util.Scanner;

public class Main {
    private static University university = new University();

    public static void main(String[] args) {
        initializeUniversityData();
        runMenu();
    }

    // Carga los datos requeridos por las instrucciones
    private static void initializeUniversityData() {
        // 1. Mínimo 4 profesores (2 Full-Time, 2 Part-Time)
        Teacher t1 = new FullTimeTeacher("Dr. Robert Ford", 2000, 5);
        Teacher t2 = new FullTimeTeacher("Prof. Sarah Connor", 2200, 8);
        Teacher t3 = new PartTimeTeacher("Prof. John Doe", 50, 20);
        Teacher t4 = new PartTimeTeacher("Dr. Alan Grant", 60, 15);

        university.addTeacher(t1);
        university.addTeacher(t2);
        university.addTeacher(t3);
        university.addTeacher(t4);

        // 2. Mínimo 6 estudiantes
        Student s1 = new Student("Alice Johnson", 20);
        Student s2 = new Student("Bob Smith", 22);
        Student s3 = new Student("Charlie Brown", 19);
        Student s4 = new Student("Diana Prince", 21);
        Student s5 = new Student("Ethan Hunt", 23);
        Student s6 = new Student("Fiona Gallagher", 20);

        university.addStudent(s1);
        university.addStudent(s2);
        university.addStudent(s3);
        university.addStudent(s4);
        university.addStudent(s5);
        university.addStudent(s6);

        // 3. Mínimo 4 clases
        UniversityClass c1 = new UniversityClass("Computer Science 101", "Building A - Room 101", t1);
        c1.addStudent(s1);
        c1.addStudent(s2);

        UniversityClass c2 = new UniversityClass("Calculus II", "Building B - Room 204", t2);
        c2.addStudent(s3);
        c2.addStudent(s4);

        UniversityClass c3 = new UniversityClass("Physics I", "Building C - Room 302", t3);
        c3.addStudent(s1);
        c3.addStudent(s5);

        UniversityClass c4 = new UniversityClass("Software Architecture", "Lab 2", t4);
        c4.addStudent(s2);
        c4.addStudent(s6);

        university.addClass(c1);
        university.addClass(c2);
        university.addClass(c3);
        university.addClass(c4);
    }

    private static void runMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n==========================================");
            System.out.println("    UNIVERSITY SYSTEM - MAIN MENU         ");
            System.out.println("==========================================");
            System.out.println("1. Print all professors with their data");
            System.out.println("2. Print all classes & select a class to view details");
            System.out.println("3. Create a new student & add to an existing class");
            System.out.println("4. Create a new class with teacher & students");
            System.out.println("5. List all classes for a student (search by ID)");
            System.out.println("6. Exit");
            System.out.print("Select an option (1-6): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            System.out.println("------------------------------------------");

            switch (choice) {
                case 1:
                    for (Teacher t : university.getTeachers()) {
                        System.out.println(t);
                    }
                    break;

                case 2:
                    for (int i = 0; i < university.getClasses().size(); i++) {
                        System.out.println((i + 1) + ". " + university.getClasses().get(i).getClassName());
                    }
                    System.out.print("Select class number for details (0 to exit): ");
                    int classIdx = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (classIdx >= 0 && classIdx < university.getClasses().size()) {
                        UniversityClass selected = university.getClasses().get(classIdx);
                        System.out.println("\n=== CLASS DETAILS ===");
                        System.out.println("Class: " + selected.getClassName());
                        System.out.println("Room:  " + selected.getAssignedClassroom());
                        System.out.println("Teacher: " + selected.getTeacher().getName());
                        System.out.println("Students:");
                        for (Student st : selected.getStudents()) {
                            System.out.println("  - " + st);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Student Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    Student newStudent = new Student(name, age);
                    university.addStudent(newStudent);

                    System.out.println("Select class to enroll student:");
                    for (int i = 0; i < university.getClasses().size(); i++) {
                        System.out.println((i + 1) + ". " + university.getClasses().get(i).getClassName());
                    }
                    int targetClass = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (targetClass >= 0 && targetClass < university.getClasses().size()) {
                        university.getClasses().get(targetClass).addStudent(newStudent);
                        System.out.println("-> Student enrolled successfully!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Class Name: ");
                    String className = scanner.nextLine();
                    System.out.print("Enter Classroom: ");
                    String classroom = scanner.nextLine();

                    System.out.println("Select a Teacher:");
                    for (int i = 0; i < university.getTeachers().size(); i++) {
                        System.out.println((i + 1) + ". " + university.getTeachers().get(i).getName());
                    }
                    int teacherIdx = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (teacherIdx >= 0 && teacherIdx < university.getTeachers().size()) {
                        Teacher t = university.getTeachers().get(teacherIdx);
                        UniversityClass newClass = new UniversityClass(className, classroom, t);
                        university.addClass(newClass);
                        System.out.println("-> Class created successfully!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Student ID to search: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    boolean found = false;
                    System.out.println("\nClasses enrolled:");
                    for (UniversityClass uc : university.getClasses()) {
                        for (Student st : uc.getStudents()) {
                            if (st.getId() == id) {
                                System.out.println("  - " + uc.getClassName() + " (" + uc.getAssignedClassroom() + ")");
                                found = true;
                                break;
                            }
                        }
                    }
                    if (!found) {
                        System.out.println("No classes found for Student ID " + id);
                    }
                    break;

                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
        scanner.close();
    }
}

