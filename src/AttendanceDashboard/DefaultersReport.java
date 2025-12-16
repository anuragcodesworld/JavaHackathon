package AttendanceDashboard;

import java.util.Map;

public class DefaultersReport extends AbstractReport {
    private RiskStrategy riskStrategy;

    public DefaultersReport(Map<Student, Metrics> data, RiskStrategy riskStrategy) {
        super(data);
        this.riskStrategy = riskStrategy;
    }

    @Override
    public void generate() throws Exception {

        // CLI OUTPUT INSTEAD OF CSV FILE
        System.out.println("Student ID\tName\tAttendance %\tMarks\tReason");

        for (Map.Entry<Student, Metrics> entry : data.entrySet()) {
            Student student = entry.getKey();
            Metrics metrics = entry.getValue();

            if (riskStrategy.isAtRisk(metrics)) {
                System.out.printf(
                        "%s\t%s\t%.2f\t\t%.2f\t%s%n",
                        student.getId(),
                        student.getName(),
                        metrics.getAttendancePercentage(),
                        metrics.getMarks(),
                        riskStrategy.getReason(metrics)
                );
            }
        }
    }
}
