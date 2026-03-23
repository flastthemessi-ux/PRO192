package model;

public class Salary {
    private String employeeId;
    private int month;
    private int year;

    private int totalWorkingDay;
    private int absenceDays;
    private int overtimeHours;

    private  double totalSalary;

    public Salary(String employeeId, int month, int year) {
        this.employeeId = employeeId;
        this.month = month;
        this.year = year;
    }

    // Hàm getter
    public String getEmployeeId() {
        return employeeId;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public int getTotalWorkingDay() {
        return totalWorkingDay;
    }

    public int getAbsenceDays() {
        return absenceDays;
    }

    public int getOvertimeHours() {
        return overtimeHours;
    }

    public double getTotalSalary() {
        return totalSalary;
    }

    // Hàm setter
    public void setTotalWorkingDay(int totalWorkingDay) {
        if (totalWorkingDay >= 0)
            this.totalWorkingDay = totalWorkingDay;
    }

    public void setAbsenceDays(int absenceDays) {
        if (absenceDays >= 0)
            this.absenceDays = absenceDays;
    }

    public void setOvertimeHours(int overtimeHours) {
        if (overtimeHours >= 0)
            this.overtimeHours = overtimeHours;
    }

    public void addWorkingDay() {
        totalWorkingDay++;
    }

    public void addAbsentDay() {
        absenceDays++;
    }

    public void calculateTotalSalary (double basicSalary, double overtimeRate) {
        double overtimePay = overtimeHours * overtimeRate;
        double absenceDeduction = absenceDays * 100000;

        totalSalary = basicSalary + overtimePay - absenceDeduction;
    }

    @Override
    public String toString() {
        return "Employee ID: " + employeeId +
                "\nMonth/Year: " + month + "/" + year +
                "\nTotal Working Days: " + totalWorkingDay +
                "\nOvertime Hours: " + overtimeHours +
                "\nAbsence Days: " + absenceDays +
                "\nTotal Salary: " + String.format("%,.0f", totalSalary) + " VND";
    }
}
