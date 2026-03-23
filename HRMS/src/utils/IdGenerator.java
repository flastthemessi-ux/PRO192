package utils;

public class IdGenerator {

    private static int counter = 1;

    public static String generateEmployeeId(String type, String department) {

        // check type
        if (type == null || type.equals("")) {
            System.out.println("Type is required! (FullTime or PartTime)");
            return null;
        }

        // check department
        if (department == null || department.equals("")) {
            System.out.println("Department is required!");
            return null;
        }

        // tránh lỗi substring
        if (department.length() < 2) {
            System.out.println("Department must have at least 2 characters!");
            return null;
        }

        // lấy chữ cái đầu của type
        String t = type.substring(0, 1).toUpperCase();

        // lấy 2 chữ cái đầu của department
        String d = department.substring(0, 2).toUpperCase();

        // tạo số
        String number = String.format("%03d", counter);

        counter++;

        return t + d + number;
    }
}