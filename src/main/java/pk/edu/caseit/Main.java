package pk.edu.caseit;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        StudentRecord record = new StudentRecord("Javed", new Date());
        System.out.println(record.getStudentName());
        System.out.println(record.getEnrollmentDate());
    }
}
