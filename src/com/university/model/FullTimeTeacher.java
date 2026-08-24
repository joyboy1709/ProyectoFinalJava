package com.university.model;

public class FullTimeTeacher extends Teacher {
    private int experienceYears;

    public FullTimeTeacher(String name, double baseSalary, int experienceYears) {
        super(name, baseSalary);
        this.experienceYears = experienceYears;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    @Override
    public double calculateSalary() {
        // aqui usamos el metodo abstracto
        return getBaseSalary() * (1.10 * experienceYears);
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: Full-Time | Exp Years: " + experienceYears;
    }
}
