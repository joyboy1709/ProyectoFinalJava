package com.university.model;

public abstract class Teacher {
    private String name;
    private double baseSalary;

    public Teacher(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    // Polimorfismo
    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Teacher: " + name + " | Total Salary: $" + String.format("%.2f", calculateSalary());
    }
}