package com.university.model;

public class Student {
    private static int idCounter = 1; // Atributo estático para IDs autoincrementables
    private int id;
    private String name;
    private int age;

    public Student(String name, int age) {
        this.id = idCounter++;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Student: " + name + " | Age: " + age;
    }
}
