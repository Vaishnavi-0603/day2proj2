# 🏫 School Staff Management System

A console-based Java application to manage teaching and non-teaching staff in a school — built with core Java OOP principles.

---

## 💡 What This Project Does

This system lets you:
- Add different types of school staff (Teachers, Admin Staff, Principal, Interns)
- View detailed profiles of all staff members
- Calculate and display the total salary payout for the school

All through a simple, interactive console menu powered by `Scanner`.

---

## 🧱 OOP Concepts Applied

| Concept | Where It's Used |
|---|---|
| **Abstraction** | `Staff` is an abstract class — you can't create a raw `Staff` object, only its subtypes |
| **Inheritance** | `Teacher`, `AdminStaff`, `Intern` extend `Staff`; `Principal` extends `Teacher` |
| **Polymorphism** | Each class overrides `calculateSalary()` and `displayDetails()` with its own logic |
| **Encapsulation** | All fields are `private`, accessed via getters |
| **Service Layer** | `StaffService` separates business logic from the main class |

---

## 📁 Project Structure

```
day2proj2/
└── src/main/java/com/day2proj2/
    ├── models/
    │   ├── Staff.java          ← Abstract base class
    │   ├── Teacher.java        ← baseSalary + incentive, 10% tax
    │   ├── AdminStaff.java     ← baseSalary + overtime, 8% tax
    │   ├── Principal.java      ← Extends Teacher + allowance, 15% tax
    │   └── Intern.java         ← Fixed stipend, zero tax
    ├── services/
    │   └── StaffService.java   ← Add, display, total payout
    └── App.java                ← Main class with Scanner menu
```

---

## 💰 Salary & Tax Logic

| Staff Type | Salary Formula | Tax Rate |
|---|---|---|
| Teacher | `baseSalary + incentive` | 10% |
| Admin Staff | `baseSalary + (overtimeHours × hourlyRate)` | 8% |
| Principal | `Teacher salary + allowance` | 15% |
| Intern | Fixed stipend | 0% (Tax Exempt) |

---

## ▶️ How to Run

**Using Maven:**
```bash
mvn compile exec:java -Dexec.mainClass="com.day2proj2.App"
```

**Using VS Code:**
Click the `▶ Run` button above the `main` method in `App.java`.

---

## 🖥️ Sample Console Output

```
╔══════════════════════════════════════╗
║   School Staff Management System     ║
╚══════════════════════════════════════╝

-------- MENU --------
1. Add Teacher
2. Add Admin Staff
3. Add Principal
4. Add Intern
5. Display All Staff
6. Total Salary Payout
7. Exit
----------------------

[ Teacher ]
  ID      :kit_id002
  Name    : Kaviya
  Subject : Mathematics
  Salary  : $55000.0
  Tax     : $5500.00
---------------------------------------

========== Salary Summary ==========
  Total Staff   : 4
  Total Payout  : $215000.00
=====================================
```

---

## 🛠️ Tech Stack

- Java 17
- Maven (`maven-archetype-quickstart`)
- No external dependencies

---

## 📚 Key Takeaway

> Real-world systems are built on layers — models hold data, services handle logic, and the main class just orchestrates. This project is a small but solid example of that pattern.
