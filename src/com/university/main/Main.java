package com.university.main;

import com.university.model.*;
import java.util.Scanner;

public class
Main {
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
            System.out.println("    SISTEMA UNIVERSITARIO - MENÚ PRINCIPAL");
            System.out.println("==========================================");
            System.out.println("1. Mostrar todos los profesores con sus datos");
            System.out.println("2. Mostrar todas las clases y seleccionar una para ver detalles");
            System.out.println("3. Crear un nuevo estudiante y agregarlo a una clase existente");
            System.out.println("4. Crear una nueva clase con profesor y estudiantes");
            System.out.println("5. Listar todas las clases de un estudiante (buscar por ID)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción (1-6): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Ingrese un número.");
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
                    System.out.print("Seleccione el número de la clase para ver detalles (0 para salir): ");
                    int classIdx = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (classIdx >= 0 && classIdx < university.getClasses().size()) {
                        UniversityClass selected = university.getClasses().get(classIdx);
                        System.out.println("\n=== DETALLES DE LA CLASE ===");
                        System.out.println("Clase: " + selected.getClassName());
                        System.out.println("Aula:  " + selected.getAssignedClassroom());
                        System.out.println("Profesor: " + selected.getTeacher().getName());
                        System.out.println("Estudiantes:");
                        for (Student st : selected.getStudents()) {
                            System.out.println("  - " + st);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre del estudiante: ");
                    String name = scanner.nextLine();
                    System.out.print("Ingrese la edad del estudiante: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    Student newStudent = new Student(name, age);
                    university.addStudent(newStudent);

                    System.out.println("Seleccione la clase para matricular al estudiante:");
                    for (int i = 0; i < university.getClasses().size(); i++) {
                        System.out.println((i + 1) + ". " + university.getClasses().get(i).getClassName());
                    }
                    int targetClass = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (targetClass >= 0 && targetClass < university.getClasses().size()) {
                        university.getClasses().get(targetClass).addStudent(newStudent);
                        System.out.println("-> Estudiante matriculado exitosamente!");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el nombre de la clase: ");
                    String className = scanner.nextLine();
                    System.out.print("Ingrese el aula: ");
                    String classroom = scanner.nextLine();

                    System.out.println("Seleccione un profesor:");
                    for (int i = 0; i < university.getTeachers().size(); i++) {
                        System.out.println((i + 1) + ". " + university.getTeachers().get(i).getName());
                    }
                    int teacherIdx = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (teacherIdx >= 0 && teacherIdx < university.getTeachers().size()) {
                        Teacher t = university.getTeachers().get(teacherIdx);
                        UniversityClass newClass = new UniversityClass(className, classroom, t);
                        university.addClass(newClass);
                        System.out.println("-> Clase creada exitosamente!");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el ID del estudiante a buscar: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    boolean found = false;
                    System.out.println("\nClases inscritas:");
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
                        System.out.println("No se encontraron clases para el estudiante con ID " + id);
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        }
        scanner.close();
    }
}

