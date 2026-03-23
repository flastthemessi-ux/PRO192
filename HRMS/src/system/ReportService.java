package system;

import model.Employee;
import model.Salary;
import utils.InputValidator;

public class ReportService {

    private EmployeeService employeeService;
    private AttendanceService attendanceService;
    private SalaryService salaryService;

    public ReportService(EmployeeService e, AttendanceService a, SalaryService s){
        this.employeeService = e;
        this.attendanceService = a;
        this.salaryService = s;
    }

    // B7: Low Attendance Report
    public void lowAttendance(int m, int y){

        if (!InputValidator.checkMonth(m) || !InputValidator.checkYear(y)) {
            System.out.println("Invalid month/year!");
            return;
        }

        System.out.println("----------- LOW ATTENDANCE REPORT -----------");

        boolean found = false;

        for(Employee e : employeeService.viewAll()){
            int absent = attendanceService.countAbsenceDays(e.getEmployeeId(), m, y);

            if(absent > 3){ // BR12
                System.out.printf("%-5s %-20s %d absent days\n",
                        e.getEmployeeId(),
                        e.getName(),
                        absent);
                found = true;
            }
        }

        if(!found){
            System.out.println("No employees found.");
        }

        System.out.println("--------------------------------------------");
    }

    // B8: Highest Paid Employees
    public void highestSalary(int m, int y){

        if (!InputValidator.checkMonth(m) || !InputValidator.checkYear(y)) {
            System.out.println("Invalid month/year!");
            return;
        }

        System.out.println("----------- HIGHEST PAID EMPLOYEES -----------");

        double max = 0;

        // Tìm lương cao nhất theo tháng/năm (BR13)
        for(Salary s : salaryService.getAll()){
            if(s.getMonth() == m && s.getYear() == y){
                if(s.getTotalSalary() > max){
                    max = s.getTotalSalary();
                }
            }
        }

        boolean found = false;

        // In ra employee có lương cao nhất
        for(Salary s : salaryService.getAll()){
            if(s.getMonth() == m && s.getYear() == y
                    && s.getTotalSalary() == max){

                Employee e = employeeService.findById(s.getEmployeeId());

                if(e != null){
                    System.out.printf("%-5s %-20s %,.0f VND\n",
                            s.getEmployeeId(),
                            e.getName(),
                            s.getTotalSalary());
                    found = true;
                }
            }
        }

        if(!found){
            System.out.println("No data.");
        }

        System.out.println("---------------------------------------------");
    }
}