package system;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import enums.AttendanceStatus;
import model.Attendance;
import utils.InputValidator;

public class AttendanceService {

    private List<Attendance> attendanceList = new ArrayList<>();
    private EmployeeService employeeService;

    public AttendanceService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ================= RECORD =================
    public void recordAttendance(Attendance a) {

        // BR3: employee phải tồn tại
        if (!InputValidator.checkEmployeeExists(a.getEmployeeId(), employeeService)) {
            System.out.println("Employee not found!");
            return;
        }

        // BR4: mỗi ngày chỉ 1 record
        if (!InputValidator.isUniqueAttendance(a.getEmployeeId(), a.getDate(), attendanceList)) {
            System.out.println("Attendance already exists!");
            return;
        }

        // validate overtime
        if (!InputValidator.checkOvertime(a.getOvertimeHours())) {
            System.out.println("Invalid overtime!");
            return;
        }

        attendanceList.add(a);
        System.out.println("Attendance recorded successfully!");
    }

    // ================= UPDATE =================
    public void updateAttendance(String empId, LocalDate date,
                                 AttendanceStatus status, int overtime) {

        for (Attendance a : attendanceList) {
            if (a.getEmployeeId().equals(empId)
                    && a.getDate().equals(date)) {

                a.setStatus(status);
                a.setOvertimeHours(overtime);

                System.out.println("Attendance updated!");
                return;
            }
        }

        System.out.println("Attendance not found!");
    }

    // ================= GET =================
    public List<Attendance> getByEmployee(String empId) {

        if (employeeService.findById(empId) == null) {
            System.out.println("Employee not found!");
            return new ArrayList<>();
        }

        List<Attendance> result = new ArrayList<>();

        for (Attendance a : attendanceList) {
            if (a.getEmployeeId().equals(empId)) {
                result.add(a);
            }
        }

        return result;
    }

    // ================= COUNT =================
    public int countWorkingDays(String empId, int m, int y) {

        int c = 0;

        for (Attendance a : attendanceList) {
            if (a.getEmployeeId().equals(empId)
                    && a.isInMonth(m, y)
                    && a.isPresent()) {
                c++;
            }
        }

        return c;
    }

    public int countAbsenceDays(String empId, int m, int y) {

        int c = 0;

        for (Attendance a : attendanceList) {
            if (a.getEmployeeId().equals(empId)
                    && a.isInMonth(m, y)
                    && a.isAbsent()) {
                c++;
            }
        }

        return c;
    }

    public int countLeaveDays(String empId, int m, int y) {

        int c = 0;

        for (Attendance a : attendanceList) {
            if (a.getEmployeeId().equals(empId)
                    && a.isInMonth(m, y)
                    && a.isLeave()) {
                c++;
            }
        }

        return c;
    }

    public int countOvertime(String empId, int m, int y) {

        int total = 0;

        for (Attendance a : attendanceList) {
            if (a.getEmployeeId().equals(empId)
                    && a.isInMonth(m, y)
                    && a.isPresent()) {
                total += a.getOvertimeHours();
            }
        }

        return total;
    }

    // ================= VIEW =================
    public void viewHistory(String empId) {

        List<Attendance> list = getByEmployee(empId);

        if (list.isEmpty()) {
            System.out.println("No attendance data!");
            return;
        }

        // sort theo ngày
        list.sort((a1, a2) -> a1.getDate().compareTo(a2.getDate()));

        System.out.println("-----------------------------------------");
        System.out.println("Date        Status     Overtime");
        System.out.println("-----------------------------------------");

        for (Attendance a : list) {
            System.out.printf("%-12s %-10s %-5d\n",
                    a.getDate(),
                    a.getStatus(),
                    a.getOvertimeHours());
        }

        System.out.println("-----------------------------------------");
    }

    // ================= REPORT =================
    public boolean isLowAttendance(String empId, int m, int y, int threshold) {
        return countAbsenceDays(empId, m, y) > threshold;
    }

    // ================= SUPPORT FOR SALARY =================
    public int getTotalWorkingDays(String empId, int m, int y) {
        return countWorkingDays(empId, m, y);
    }

    public int getTotalAbsentDays(String empId, int m, int y) {
        return countAbsenceDays(empId, m, y);
    }

    public int getTotalOvertime(String empId, int m, int y) {
        return countOvertime(empId, m, y);
    }
}