package view;


import system.HRMSystem;
import model.*;
import enums.*;


import java.io.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import static utils.InputValidator.inputValidString;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HRMSystem system = new HRMSystem();

        while (true) {
            System.out.println("\n======================================");
            System.out.println("      HUMAN RESOURCE MANAGEMENT");
            System.out.println("======================================");
            System.out.println("1. Manage Employees");
            System.out.println("2. Attendance Management");
            System.out.println("3. Salary Management");
            System.out.println("4. Reports");
            System.out.println("5. Exit");
            System.out.println("--------------------------------------");
            System.out.print("Choose an option: ");

            int choice = inputInt(sc);

            switch (choice) {

                // ================= EMPLOYEE =================
                case 1:
                    System.out.println("\n--- EMPLOYEE MANAGEMENT ---");
                    System.out.println("1. Add Employee");
                    System.out.println("2. View All");
                    System.out.println("3. Update Employee");
                    System.out.print("Choose: ");

                    int empChoice = inputInt(sc);

                    // ADD
                    if (empChoice == 1) {
                        System.out.println("----------- ADD EMPLOYEE -----------");

                        String name = inputValidString(sc, "Full Name: ");
                        String dep = inputValidString(sc, "Department: ");
                        String job = inputValidString(sc, "Job Title: ");

                        String type;
                        while (true) {
                            System.out.print("Type (full/part): ");
                            type = sc.nextLine();
                            if (type.equalsIgnoreCase("full") || type.equalsIgnoreCase("part")) {
                                break;
                            }
                            System.out.println("Invalid type! Enter 'full' or 'part'");
                        }

                        LocalDate date = inputDate(sc);

                        double salary = inputDouble(sc, "Basic Salary: ");

                        system.getEmployeeService().addEmployee(
                                type, name, dep, job, date, salary
                        );
                    }

                    // ================= VIEW =================
                    else if (empChoice == 2) {
                        List<Employee> list = system.getEmployeeService().viewAll();

                        System.out.println("--------------- EMPLOYEE LIST -----------------------------------------");
                        System.out.printf("%-6s %-18s %-13s %-18s %-12s\n",
                                "ID", "Name", "Department", "Job Title", "Salary");
                        System.out.println("-----------------------------------------------------------------------");

                        for (Employee e : list) {
                            System.out.printf("%-6s %-18s %-13s %-18s %-12.0f\n",
                                    e.getEmployeeId(),
                                    e.getName(),
                                    e.getDepartment(),
                                    e.getJobTitle(),
                                    e.getBasicSalary());
                        }

                        System.out.println("-----------------------------------------------------------------------");
                    }

                    // UPDATE
                    else if (empChoice == 3) {
                        System.out.print("Enter Employee ID: ");
                        String id = sc.nextLine();

                        Employee e = system.getEmployeeService().findById(id);

                        if (e == null) {
                            System.out.println("Not found!");
                            break;
                        }

                        System.out.print("New Department (blank to skip): ");
                        String dep = sc.nextLine();

                        System.out.print("New Job Title (blank to skip): ");
                        String job = sc.nextLine();

                        if (!dep.isEmpty()) e.setDepartment(dep);
                        if (!job.isEmpty()) e.setJobTitle(job);

                        System.out.println("Updated successfully.");
                    }

                    break;

                // ================= ATTENDANCE =================
                case 2:
                    System.out.println("\n--- ATTENDANCE ---");
                    System.out.println("1. Record Attendance");
                    System.out.println("2. View History");
                    System.out.print("Choose: ");

                    int at = inputInt(sc);

                    // RECORD
                    if (at == 1) {
                        System.out.println("----------- RECORD ATTENDANCE -----------");

                        System.out.print("Employee ID: ");
                        String empId = sc.nextLine();

                        LocalDate d = inputDate(sc);

                        AttendanceStatus status;
                        while (true) {
                            try {
                                System.out.print("Status (Present/Absent/Leave): ");
                                status = AttendanceStatus.valueOf(sc.nextLine().toUpperCase());
                                break;
                            } catch (Exception e) {
                                System.out.println("Invalid status!");
                            }
                        }

                        int ot = inputInt(sc, "Overtime Hours: ");

                        Attendance a = new Attendance(empId, d, status, ot);

                        system.getAttendanceService().recordAttendance(a);
                    }

                    // VIEW HISTORY
                    else if (at == 2) {
                        System.out.print("Employee ID: ");
                        String empId = sc.nextLine();

                        List<Attendance> list =
                                system.getAttendanceService().getByEmployee(empId);

                        System.out.println("-----------------------------------------");
                        System.out.printf("%-12s %-10s %-10s\n", "Date", "Status", "OT");

                        for (Attendance a : list) {
                            System.out.printf("%-12s %-10s %-10d\n",
                                    a.getDate(),
                                    a.getStatus(),
                                    a.getOvertimeHours());
                        }
                        System.out.println("-----------------------------------------");
                    }

                    break;

                // ================= SALARY =================
                case 3:
                    System.out.println("----------- CALCULATE SALARY -----------");

                    System.out.print("Employee ID: ");
                    String sid = sc.nextLine();

                    int m = inputInt(sc, "Month: ");
                    int y = inputInt(sc, "Year: ");

                    system.getSalaryService().calculateSalary(sid, m, y);
                    break;

                // ================= REPORT =================
                case 4:
                    System.out.println("\n--- REPORTS ---");
                    System.out.println("1. Low Attendance");
                    System.out.println("2. Highest Salary");
                    System.out.print("Choose: ");

                    int r = inputInt(sc);

                    int rm = inputInt(sc, "Month: ");
                    int ry = inputInt(sc, "Year: ");

                    if (r == 1) {
                        system.getReportService().lowAttendance(rm, ry);
                    } else {
                        system.getReportService().highestSalary(rm, ry);
                    }

                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= HELPER METHODS =================

    public static int inputInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }

    public static int inputInt(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number!");
            }
        }
    }

    public static double inputDouble(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number!");
            }
        }
    }

    public static LocalDate inputDate(Scanner sc) {
        while (true) {
            try {
                System.out.print("Date (yyyy-mm-dd): ");
                return LocalDate.parse(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid date!");
            }
        }
    }


}