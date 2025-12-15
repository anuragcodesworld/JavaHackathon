package AttendanceDashboard;

import java.io.PrintWriter;
import java.util.Map;

public class CorrelationReport extends AbstractReport {

    public CorrelationReport(Map<Student, Metrics> data) {
        super(data);
    }

    @Override
    public void generate(String filename) throws Exception {
        double[] attendance = new double[data.size()];
        double[] marks = new double[data.size()];
        int i = 0;
        for (Metrics m : data.values()) {
            attendance[i] = m.getAttendancePercentage();
            marks[i] = m.getMarks();
            i++;
        }

        double correlation = calculateCorrelation(attendance, marks);

        try (PrintWriter writer = new PrintWriter(filename)) {
            writer.println("Attendance-Marks Correlation Analysis");
            writer.println("====================================");
            writer.printf("Correlation Coefficient (r): %.4f%n", correlation);
            writer.println(getInterpretation(correlation));
        }
    }

    private double calculateCorrelation(double[] x, double[] y) {
        int n = x.length;
        double sumX = 0, sumY = 0, sumXY = 0;
        double sumX2 = 0, sumY2 = 0;

        for (int i = 0; i < n; i++) {
            sumX += x[i];
            sumY += y[i];
            sumXY += x[i] * y[i];
            sumX2 += x[i] * x[i];
            sumY2 += y[i] * y[i];
        }

        double numerator = n * sumXY - sumX * sumY;
        double denominator = Math.sqrt((n * sumX2 - sumX * sumX) * (n * sumY2 - sumY * sumY));

        if (denominator == 0) return 0;
        return numerator / denominator;
    }

    private String getInterpretation(double r) {
        if (r > 0.7) return "Strong positive correlation";
        if (r > 0.3) return "Moderate positive correlation";
        if (r > -0.3) return "Weak or no correlation";
        return "Negative correlation";
    }
}