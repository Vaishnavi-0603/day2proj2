package com.day2proj2.services;

import com.day2proj2.models.Staff;
import java.util.ArrayList;
import java.util.List;

public class StaffService {
    private List<Staff> staffList = new ArrayList<>();

    public void addStaff(Staff staff) {
        staffList.add(staff);
        System.out.println("✔ Staff added: " + staff.getName());
    }

    public void displayAllStaff() {
        if (staffList.isEmpty()) {
            System.out.println("No staff records found.");
            return;
        }
        System.out.println("\n========== All Staff Details ==========");
        for (Staff s : staffList) {
            s.displayDetails();
            System.out.println("---------------------------------------");
        }
    }

    public void displayTotalPayout() {
        double total = staffList.stream().mapToDouble(Staff::calculateSalary).sum();
        System.out.println("\n========== Salary Summary ==========");
        System.out.println("  Total Staff   : " + staffList.size());
        System.out.printf("  Total Payout  : $%.2f%n", total);
        System.out.println("=====================================");
    }
}
