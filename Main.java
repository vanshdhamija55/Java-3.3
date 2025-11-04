import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Attendance> attendanceDB = new ArrayList<>();

        System.out.println("============ STUDENT ATTENDANCE PORTAL ============");
        System.out.println("Enter details below (simulating JSP form):\n");

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter Status (Present/Absent): ");
        String status = sc.nextLine();

        attendanceDB.add(new Attendance(studentId, date, status));

        System.out.println("\n================= SERVER RESPONSE =================");
        System.out.println("Attendance recorded successfully!");
        System.out.println("Student ID: " + studentId);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
        System.out.println("==================================================");

        System.out.println("\nDo you want to view all attendance records? (yes/no): ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            System.out.println("\n=========== ATTENDANCE DATABASE (SIMULATED JDBC) ===========");
            System.out.printf("%-15s %-15s %-10s%n", "Student ID", "Date", "Status");
            System.out.println("-------------------------------------------------------------");
            for (Attendance record : attendanceDB) {
                System.out.printf("%-15s %-15s %-10s%n", record.studentId, record.date, record.status);
            }
            System.out.println("=============================================================");
        }

        sc.close();
    }
}

class Attendance {
    String studentId;
    String date;
    String status;

    Attendance(String studentId, String date, String status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }
}
