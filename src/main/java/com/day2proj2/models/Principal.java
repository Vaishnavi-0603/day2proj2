package com.day2proj2.models;

public class Principal extends Teacher {
    private double allowance;

    public Principal(String staffId, String name, String subject, double baseSalary, double incentive, double allowance) {
        super(staffId, name, subject, baseSalary, incentive);
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + allowance;
    }

    @Override
    public void displayDetails() {
        System.out.println("[ Principal ]");
        System.out.println("  ID         : " + getStaffId());
        System.out.println("  Name       : " + getName());
        System.out.println("  Subject    : " + getSubject());
        System.out.println("  Allowance  : $" + allowance);
        System.out.println("  Salary     : $" + calculateSalary());
        System.out.println("  Tax        : $" + String.format("%.2f", calculateSalary() * 0.15));
    }
}
