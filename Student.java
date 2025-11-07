// Student class
class Student extends Person {
    private String[] attendanceRecords;
    private int attendanceCount;

    public Student(String name, int id) {
        super(name, id);
        attendanceRecords = new String[100]; // limit to 100 attendance records
        attendanceCount = 0;
    }

    public void addAttendance(String record) {
        if (attendanceCount < attendanceRecords.length) 
        {
            attendanceRecords[attendanceCount] = record;
            attendanceCount++;
        }
    }

    public String[] getAttendanceRecords() {
        return attendanceRecords;
    }

    public int getAttendanceCount() {
        return attendanceCount;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID:\tName:\tDate:\tRemarks:");
        for (int i = 0; i < attendanceCount; i++) {
            String record = attendanceRecords[i];
            String[] parts = record.split(": ");
            if (parts.length == 2) {
                String date = parts[0];
                String remarks = parts[1];
                System.out.printf("%d\t\t%s\t%s\t%s\n", getId(), getName(), date, remarks);
            }
        }
    }
}