package system;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.Employee;
import model.FullTimeEmployee;
import model.PartTimeEmployee;
import utils.IdGenerator;

public class EmployeeService {

    public EmployeeService() {
        loadEmployee("a.BIN");
    }

    private List<Employee> employeeList = new ArrayList<>();

    // ADD
    public void addEmployee(String type, String name, String dep,
                            String job, LocalDate date, double salary) {

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        if (dep.isEmpty()) {
            System.out.println("Department cannot be empty!");
            return;
        }

        if (salary <= 0) {
            System.out.println("Salary must be > 0!");
            return;
        }

        String id = IdGenerator.generateEmployeeId(type, dep);

        if (findById(id) != null) {
            System.out.println("Duplicate ID!");
            return;
        }

        if (id == null) return;

        Employee emp;

        if (type.equalsIgnoreCase("full")) {
            emp = new FullTimeEmployee(id, name, dep, job, date, salary);
        } else {
            emp = new PartTimeEmployee(id, name, dep, job, date, salary);
        }


        employeeList.add(emp);
        System.out.println("Employee added successfully. ID: " + id);
        try{
            saveEmployee("a.BIN");
        }catch (Exception e){
            System.out.println("");
        }
    }

    // UPDATE
    public void updateEmployee(String id, String newDep, String newJob) {

        Employee e = findById(id);

        if (e == null) {
            System.out.println("Employee not found!");
            return;
        }

        if (!newDep.isEmpty()) {
            e.setDepartment(newDep);
        }

        if (!newJob.isEmpty()) {
            e.setJobTitle(newJob);
        }

        System.out.println("Employee updated successfully.");
    }

//    // REMOVE
//    public void removeEmployee(String empId) {
//        boolean removed = employeeList.removeIf(e -> e.getEmployeeId().equals(empId));
//
//        if (removed) {
//            System.out.println("Employee removed successfully.");
//        } else {
//            System.out.println("Employee not found!");
//        }
//        try{
//            saveEmployee("a.BIN");
//        }catch (Exception e){
//            System.out.println("");
//        }
//
//    }

    // FIND
    public Employee findById(String empId) {
        for (Employee e : employeeList) {
            if (e.getEmployeeId().equals(empId)) {
                return e;
            }
        }
        return null;
    }

    // VIEW
    public List<Employee> viewAll() {
        return employeeList;
    }

    // SEARCH
    public List<Employee> searchByName(String name) {
        List<Employee> result = new ArrayList<>();

        for (Employee e : employeeList) {
            if (e.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(e);
            }
        }
        return result;
    }


    public void saveEmployee(String fileName) {
        if (employeeList == null || employeeList.isEmpty()) {
            System.out.println("List is empty!");
            return;
        }

        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(fileName)))) {

            out.writeObject(employeeList);
            System.out.println("Save file successfully!");

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public void loadEmployee(String fileName) {
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("No data file found!");
            return;
        }

        try (ObjectInputStream in = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(file)))) {

            Object obj = in.readObject();

            if (obj instanceof List<?>) {
                employeeList = (List<Employee>) obj;
                System.out.println("Load file successfully!");
            }

        } catch (Exception e) {
            System.out.println("Load failed, resetting data...");
            employeeList = new ArrayList<>();
        }
    }
}