package model;

import java.time.LocalDate;
import enums.AttendanceStatus;

public class Attendance {
    private String employeeId;
    private LocalDate date;
    private AttendanceStatus status;
    private int overtimeHours;

    public Attendance(String employeeId, LocalDate date, AttendanceStatus status, int overtimeHours) {
        this.employeeId = employeeId;
        this.date = date;
        this.status = status;

        if (overtimeHours < 0) {
            overtimeHours = 0;
        }
        this.overtimeHours = overtimeHours;
    }

    public boolean isAbsent() {
        return status == AttendanceStatus.ABSENT;
    }

    public boolean isPresent() {
        return status == AttendanceStatus.PRESENT;
    }

    public boolean isInMonth(int month, int year) {
        return date.getMonthValue() == month && date.getYear() == year;
    }

    public boolean isLeave() {
        return status == AttendanceStatus.LEAVE;
    }

    // Hàm getter
    public String getEmployeeId() {
        return employeeId;
    }

    public LocalDate getDate() {
        return date;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public int getOvertimeHours() {
        return overtimeHours;
    }

    // Hàm setter


    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public void setOvertimeHours(int overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    @Override
    public String toString() {
        return date.getDayOfMonth() + "/" +
                date.getMonthValue() + "/" +
                date.getYear() + "  " +
                status + "  " +
                overtimeHours;
    }
}
