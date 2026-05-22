package com.day2proj2;

import com.day2proj2.models.*;
import com.day2proj2.services.StaffService;
import java.util.Locale;
import java.util.Scanner;

public class App {
    private static final StaffService service = new StaffService();
    private static final Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   School Staff Management System     ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addTeacher();
                case 2 -> addAdminStaff();
                case 3 -> addPrincipal();
                case 4 -> addIntern();
                case 5 -> service.displayAllStaff();
                case 6 -> service.displayTotalPayout();
                case 7 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n-------- MENU --------");
        System.out.println("1. Add Teacher");
        System.out.println("2. Add Admin Staff");
        System.out.println("3. Add Principal");
        System.out.println("4. Add Intern");
        System.out.println("5. Display All Staff");
        System.out.println("6. Total Salary Payout");
        System.out.println("7. Exit");
        System.out.println("----------------------");
    }

    private static void addTeacher() {
        System.out.println("\n-- Add Teacher --");
        String id = readString("Staff ID   : ");
        String name = readString("Name       : ");
        String subject = readString("Subject    : ");
        double base = readDouble("Base Salary: ");
        double incentive = readDouble("Incentive  : ");
        service.addStaff(new Teacher(id, name, subject, base, incentive));
    }

    private static void addAdminStaff() {
        System.out.println("\n-- Add Admin Staff --");
        String id = readString("Staff ID       : ");
        String name = readString("Name           : ");
        double base = readDouble("Base Salary    : ");
        double hours = readDouble("Overtime Hours : ");
        double rate = readDouble("Hourly Rate    : ");
        service.addStaff(new AdminStaff(id, name, base, hours, rate));
    }

    private static void addPrincipal() {
        System.out.println("\n-- Add Principal --");
        String id = readString("Staff ID   : ");
        String name = readString("Name       : ");
        String subject = readString("Subject    : ");
        double base = readDouble("Base Salary: ");
        double incentive = readDouble("Incentive  : ");
        double allowance = readDouble("Allowance  : ");
        service.addStaff(new Principal(id, name, subject, base, incentive, allowance));
    }

    private static void addIntern() {
        System.out.println("\n-- Add Intern --");
        String id = readString("Staff ID : ");
        String name = readString("Name     : ");
        double stipend = readDouble("Stipend  : ");
        service.addStaff(new Intern(id, name, stipend));
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                scanner.nextLine();
                return val;
            }
            System.out.println("  ⚠ Invalid input. Please enter a number (e.g. 5000.50)");
            scanner.nextLine();
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            }
            System.out.println("  ⚠ Invalid input. Please enter a whole number (e.g. 3)");
            scanner.nextLine();
        }
    }
}
