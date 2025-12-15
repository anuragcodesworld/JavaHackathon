package AttendanceDashboard;

import java.io.PrintWriter;
import java.util.Map;

public class DefaultersReport extends AbstractReport {
    private RiskStrategy riskStrategy;

    public DefaultersReport(Map<Student, Metrics> data, RiskStrategy riskStrategy) {
        super(data);
        this.riskStrategy = riskStrategy;
    }

    @Override
    public void generate(String filename) throws Exception {
        try (PrintWriter writer = new PrintWriter(filename)) {
            writer.println("Student ID,Name,Attendance %,Marks,Reason");
            for (Map.Entry<Student, Metrics> entry : data.entrySet()) {
                Student student = entry.getKey();
                Metrics metrics = entry.getValue();
                if (riskStrategy.isAtRisk(metrics)) {
                    writer.printf("%s,%s,%.2f,%.2f,%s%n",
                            student.getId(),
                            student.getName(),
                            metrics.getAttendancePercentage(),
                            metrics.getMarks(),
                            riskStrategy.getReason(metrics));
                }
            }
        }
    }
}