package utils;

import model.Employee;
import system.EmployeeService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class InputValidator {

    // BR1: ID không rỗng + tối thiểu 3 ký tự
    public static boolean checkEmployeeId(String employeeId) {
        return employeeId != null && employeeId.trim().length() >= 3;
    }

    // BR1: ID phải unique
    public static boolean isUniqueId(String id, List<Employee> list) {
        for (Employee e : list) {
            if (e.getEmployeeId().equalsIgnoreCase(id)) {
                return false;
            }
        }
        return true;
    }

    public static String inputValidString(Scanner sc, String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = sc.nextLine();

            if (isValidString(input)) {
                return input;
            } else {
                System.out.println("Invalid input! Only letters allowed.");
            }
        }
    }


    public static boolean checkMonth(int month) {
        return month >= 1 && month <= 12;
    }

    public static boolean checkYear(int year) {
        return year >= 2000 && year <= 2100;
    }


    // BR5: status hợp lệ
    public static boolean checkAttendanceStatus(String status) {
        if (status == null) return false;

        return status.equalsIgnoreCase("Present") ||
                status.equalsIgnoreCase("Absent") ||
                status.equalsIgnoreCase("Leave");
    }

    // BR4: mỗi ngày chỉ 1 record
    public static boolean isUniqueAttendance(String empId, LocalDate date, List<model.Attendance> list) {
        for (model.Attendance a : list) {
            if (a.getEmployeeId().equalsIgnoreCase(empId)
                    && a.getDate().equals(date)) {
                return false;
            }
        }
        return true;
    }

    // BR3: employee phải tồn tại
    public static boolean checkEmployeeExists(String id, EmployeeService service) {
        return service.findById(id) != null;
    }

    public static boolean checkOvertime(int hours) {
        return hours >= 0;
    }



    // BR10: chỉ tính lương cho ACTIVE
    public static boolean checkEmployeeActive(Employee emp) {
        return emp != null && emp.getStatus().toString().equalsIgnoreCase("ACTIVE");
    }

    public static boolean isValidString(String input) {
        return input.matches("[a-zA-Z]+");
    }
}