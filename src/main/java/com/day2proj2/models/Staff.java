package com.day2proj2.models;

public abstract class Staff {
    private String staffId;
    private String name;

    public Staff(String staffId, String name) {
        this.staffId = staffId;
        this.name = name;
    }

    public String getStaffId() { return staffId; }
    public String getName() { return name; }

    public abstract double calculateSalary();
    public abstract void displayDetails();
}
