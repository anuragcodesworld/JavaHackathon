package AttendanceDashboard;

public class Metrics {
    private int totalClasses;
    private int attendedClasses;
    private double marks;

    public Metrics(int totalClasses, int attendedClasses, double marks) {
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
        this.marks = marks;
    }

    public double getAttendancePercentage() {
        if (totalClasses == 0) return 0;
        return (attendedClasses * 100.0) / totalClasses;
    }

    public double getMarks() {
        return marks;
    }

    public int getAttendedClasses() {
        return attendedClasses;
    }
}
