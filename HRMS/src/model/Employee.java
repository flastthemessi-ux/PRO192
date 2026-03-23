package model;

import java.io.Serializable;
import java.time.LocalDate;
import enums.EmployeeStatus;

public abstract class Employee implements Serializable {
    protected String employeeId;
    protected String name;
    protected String department;
    protected String jobTitle;
    protected LocalDate startDate;
    protected double basicSalary;
    protected EmployeeStatus status;


    public Employee(String employeeId, String name, String department, String jobTitle, LocalDate startDate, double basicSalary, EmployeeStatus status) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.jobTitle = jobTitle;
        this.startDate = startDate;
        this.basicSalary = basicSalary;
        this.status = status;
    }

    // Hàm getter
    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    // Hàm setter

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    // Hàm tính lương
    public abstract double calculateSalary(int overtimeHours, int absenceDays);

    @Override
    public String toString() {
        return employeeId + " | " +
                name + " | " +
                department + " | " +
                jobTitle + " | " +
                startDate + " | " +
                basicSalary + " | " +
                status;
    }
}
