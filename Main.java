
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AttendanceManager manager = new AttendanceManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Attendance Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Attendance");
            System.out.println("4. List All Students");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter student name: ");
                String name = scanner.nextLine();
                System.out.print("Enter student ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                manager.addStudent(name, id);

            } else if (choice == 2) {
                System.out.print("Enter Date (YYYY-MM-DD): ");
                String date = scanner.nextLine();
                manager.markAttendance(date, scanner);

            } else if (choice == 3) {
                System.out.print("Enter Date (YYYY-MM-DD): ");
                String viewDate = scanner.nextLine();
                manager.viewAttendance(viewDate);

            } else if (choice == 4) {
                manager.listStudents();

            } else if (choice == 5) {
                System.out.print("Enter student ID to delete: ");
                int delId = scanner.nextInt();
                scanner.nextLine();
                manager.deleteStudent(delId);

            } else if (choice == 6) {
                System.out.println("Exiting...");
                break;

            } else {
                System.out.println("Invalid option!");
            }
        }

    }
}


