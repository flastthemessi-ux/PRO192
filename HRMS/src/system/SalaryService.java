package system;

import java.util.ArrayList;
import java.util.List;

import model.Employee;
import model.Salary;
import utils.InputValidator;

public class SalaryService {

    private List<Salary> salaryList = new ArrayList<>();
    private EmployeeService employeeService;
    private AttendanceService attendanceService;

    public SalaryService(EmployeeService e, AttendanceService a){
        this.employeeService = e;
        this.attendanceService = a;
    }

    // ================= CALCULATE =================
    public Salary calculateSalary(String empId, int m, int y){

        // validate month/year
        if (!InputValidator.checkMonth(m)) {
            System.out.println("Invalid month!");
            return null;
        }

        if (!InputValidator.checkYear(y)) {
            System.out.println("Invalid year!");
            return null;
        }

        // check employee
        Employee emp = employeeService.findById(empId);

        if(emp == null){
            System.out.println("Employee not found!");
            return null;
        }

        // chỉ tính cho ACTIVE
        if (!InputValidator.checkEmployeeActive(emp)) {
            System.out.println("Employee not active!");
            return null;
        }

        // tránh duplicate
        for (Salary s : salaryList) {
            if (s.getEmployeeId().equals(empId)
                    && s.getMonth() == m
                    && s.getYear() == y) {

                System.out.println("Salary already calculated!");
                return s;
            }
        }

        // lấy dữ liệu attendance
        int work = attendanceService.countWorkingDays(empId, m, y);
        int absent = attendanceService.countAbsenceDays(empId, m, y);
        int ot = attendanceService.countOvertime(empId, m, y);

        // overtime rate
        double rate;
        if (emp.getClass().getSimpleName().equals("FullTimeEmployee")) {
            rate = 80000;
        } else {
            rate = 50000;
        }

        // tạo salary
        Salary s = new Salary(empId, m, y);
        s.setTotalWorkingDay(work);
        s.setAbsenceDays(absent);
        s.setOvertimeHours(ot);

        // tính lương
        s.calculateTotalSalary(emp.getBasicSalary(), rate);

        salaryList.add(s);

        // output
        System.out.println("Salary calculated successfully.");
        System.out.println("Total Working Days: " + work);
        System.out.println("Overtime Hours: " + ot);
        System.out.println("Absence Days: " + absent);
        System.out.println("Total Salary: " + s.getTotalSalary() + " VND");

        return s;
    }

    // ================= VIEW =================
    public void viewSalary(String empId, int m, int y){

        for(Salary s : salaryList){
            if(s.getEmployeeId().equals(empId)
                    && s.getMonth() == m
                    && s.getYear() == y){

                System.out.println("----------- SALARY DETAIL -----------");
                System.out.println("Employee ID: " + empId);
                System.out.println("Month/Year: " + m + "/" + y);
                System.out.println("Working Days: " + s.getTotalWorkingDay());
                System.out.println("Overtime Hours: " + s.getOvertimeHours());
                System.out.println("Absence Days: " + s.getAbsenceDays());
                System.out.println("Total Salary: " + s.getTotalSalary() + " VND");
                return;
            }
        }

        System.out.println("Salary not found!");
    }

    // ================= GET ALL =================
    public List<Salary> getAll(){
        return salaryList;
    }
}