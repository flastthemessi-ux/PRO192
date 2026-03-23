package system;

public class HRMSystem {

    private EmployeeService employeeService;
    private AttendanceService attendanceService;
    private SalaryService salaryService;
    private ReportService reportService;

    public HRMSystem(){
        employeeService = new EmployeeService();
        attendanceService = new AttendanceService(employeeService);
        salaryService = new SalaryService(employeeService, attendanceService);
        reportService = new ReportService(employeeService, attendanceService, salaryService);
    }


    public HRMSystem(EmployeeService e, AttendanceService a, SalaryService s, ReportService r){
        this.employeeService = e;
        this.attendanceService = a;
        this.salaryService = s;
        this.reportService = r;
    }

    public EmployeeService getEmployeeService() {
        return employeeService;
    }

    public AttendanceService getAttendanceService() {
        return attendanceService;
    }

    public SalaryService getSalaryService() {
        return salaryService;
    }

    public ReportService getReportService() {
        return reportService;
    }

    // optional
    public void init(){
        System.out.println("HRM System initialized successfully!");
    }
}