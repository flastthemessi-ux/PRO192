package model;

import enums.EmployeeStatus;

import java.time.LocalDate;

public class PartTimeEmployee extends Employee{
    private final double overtimeRate = 50000;

    public PartTimeEmployee(String employeeId, String name, String department, String jobTitle, LocalDate startDate, double basicSalary) {
        super(employeeId, name, department, jobTitle, startDate, basicSalary, EmployeeStatus.ACTIVE);
    }

    @Override
    public double calculateSalary(int overtimeHours, int absenceDays) {
        double overtimePay = overtimeHours * overtimeRate;
        double absenceDeduction = absenceDays * 100000;

        return basicSalary + overtimePay - absenceDeduction;
    }
}
