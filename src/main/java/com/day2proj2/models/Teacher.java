package com.day2proj2.models;

public class Teacher extends Staff {
    private String subject;
    private double baseSalary;
    private double incentive;

    public Teacher(String staffId, String name, String subject, double baseSalary, double incentive) {
        super(staffId, name);
        this.subject = subject;
        this.baseSalary = baseSalary;
        this.incentive = incentive;
    }

    public String getSubject() { return subject; }
    public double getBaseSalary() { return baseSalary; }
    public double getIncentive() { return incentive; }

    @Override
    public double calculateSalary() {
        return baseSalary + incentive;
    }

    @Override
    public void displayDetails() {
        System.out.println("[ Teacher ]");
        System.out.println("  ID      : " + getStaffId());
        System.out.println("  Name    : " + getName());
        System.out.println("  Subject : " + subject);
        System.out.println("  Salary  : $" + calculateSalary());
        System.out.println("  Tax     : $" + String.format("%.2f", calculateSalary() * 0.10));
    }
}
