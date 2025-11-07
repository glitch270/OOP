import java.io.*;
import java.util.Scanner;

// AttendanceManager class
class AttendanceManager {
    private Student[] students;
    private int studentCount;
    private String recordFile = "attendance_records.txt";

    public AttendanceManager() {
        students = new Student[100]; // limit to 100 students
        studentCount = 0;
        loadRecords();
    }

    public void addStudent(String name, int id) {
        if (studentCount < students.length) {
            students[studentCount] = new Student(name, id);
            studentCount++;
            saveRecords();
            System.out.println("Student added!");
        } else {
            System.out.println("Student list is full!");
        }
    }

    public void deleteStudent(int id) {
        boolean found = false;
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                for (int j = i; j < studentCount - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[studentCount - 1] = null;
                studentCount--;
                found = true;
                break;
            }
        }
        if (found) {
            saveRecords();
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public void markAttendance(String date, Scanner scanner) {
        for (int i = 0; i < studentCount; i++) {
            Student student = students[i];
            System.out.print("Name: " + student.getName() + " remarks (Present/Absent): ");
            String status = scanner.nextLine();
            student.addAttendance(date + ": " + status);
        }
        saveRecords();
        System.out.println("Attendance marked for all students!");
    }

    public void viewAttendance(String date) {
        System.out.println("Date(" + date + ")");
        System.out.println("ID:\t\tName:\t\tRemarks:");
        for (int i = 0; i < studentCount; i++) {
            Student student = students[i];
            String status = "Absent";
            String[] records = student.getAttendanceRecords();
            for (int j = 0; j < student.getAttendanceCount(); j++) {
                if (records[j].startsWith(date + ": ")) {
                    status = records[j].substring(date.length() + 2);
                    break;
                }
            }
            System.out.printf("%d\t%s\t\t%s\n", student.getId(), student.getName(), status);
        }
    }

    public void listStudents() {
        if (studentCount == 0) {
            System.out.println("No students found.");
        } else {
            for (int i = 0; i < studentCount; i++) {
                System.out.println("ID: " + students[i].getId() + ", Name: " + students[i].getName());
            }
        }
    }

    public void saveRecords() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(recordFile));
            for (int i = 0; i < studentCount; i++) {
                Student student = students[i];
                if (student.getAttendanceCount() == 0) {
                    writer.println(student.getId() + "," + student.getName() + ",,");
                } else {
                    for (int j = 0; j < student.getAttendanceCount(); j++) {
                        String record = student.getAttendanceRecords()[j];
                        String[] parts = record.split(": ");
                        if (parts.length == 2) {
                            writer.println(student.getId() + "," + student.getName() + "," + parts[0] + "," + parts[1]);
                        }
                    }
                }
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    public void loadRecords() {
        File file = new File(recordFile);
        if (file.exists()) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 2) {
                        int id = Integer.parseInt(parts[0]);
                        String name = parts[1];
                        Student existing = findStudentById(id);

                        if (existing == null) {
                            existing = new Student(name, id);
                            students[studentCount] = existing;
                            studentCount++;
                        }

                        if (parts.length == 4) {
                            String date = parts[2];
                            String remarks = parts[3];
                            if (!date.isEmpty() && !remarks.isEmpty()) {
                                existing.addAttendance(date + ": " + remarks);
                            }
                        }
                    }
                }
                reader.close();
            } catch (IOException e) {
                System.err.println("Error loading records: " + e.getMessage());
            }
        } else {
            System.out.println("No record file found, starting fresh.");
        }
    }

    private Student findStudentById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }
}