package com.day2proj2.models;

public class Intern extends Staff {
    private double stipend;

    public Intern(String staffId, String name, double stipend) {
        super(staffId, name);
        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {
        return stipend;
    }

    @Override
    public void displayDetails() {
        System.out.println("[ Intern ]");
        System.out.println("  ID      : " + getStaffId());
        System.out.println("  Name    : " + getName());
        System.out.println("  Stipend : $" + stipend);
        System.out.println("  Tax     : $0.00 (Tax Exempt)");
    }
}
