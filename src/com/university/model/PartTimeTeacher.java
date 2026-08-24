package com.university.model;

public class PartTimeTeacher extends Teacher {
    private int activeHoursPerWeek;

    public PartTimeTeacher(String name, double baseSalary, int activeHoursPerWeek) {
        super(name, baseSalary);
        this.activeHoursPerWeek = activeHoursPerWeek;
    }

    public int getActiveHoursPerWeek() {
        return activeHoursPerWeek;
    }

    public void setActiveHoursPerWeek(int activeHoursPerWeek) {
        this.activeHoursPerWeek = activeHoursPerWeek;
    }

    @Override
    public double calculateSalary() {
        //salario base multiplicado por sus horas activas por semana
        return getBaseSalary() * activeHoursPerWeek;
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: Part-Time | Active Hours/Week: " + activeHoursPerWeek;
    }
}
