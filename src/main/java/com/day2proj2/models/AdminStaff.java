package com.day2proj2.models;

public class AdminStaff extends Staff {
    private double baseSalary;
    private double overtimeHours;
    private double hourlyRate;

    public AdminStaff(String staffId, String name, double baseSalary, double overtimeHours, double hourlyRate) {
        super(staffId, name);
        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (overtimeHours * hourlyRate);
    }

    @Override
    public void displayDetails() {
        System.out.println("[ Admin Staff ]");
        System.out.println("  ID             : " + getStaffId());
        System.out.println("  Name           : " + getName());
        System.out.println("  Base Salary    : $" + baseSalary);
        System.out.println("  Overtime Hours : " + overtimeHours + " hrs @ $" + hourlyRate + "/hr");
        System.out.println("  Total Salary   : $" + calculateSalary());
        System.out.println("  Tax            : $" + String.format("%.2f", calculateSalary() * 0.08));
    }
}
