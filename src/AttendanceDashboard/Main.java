package AttendanceDashboard;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        try {
            int totalClasses = 100; 

            Map<Student, Metrics> data =
                    Analyzer.loadData("attendance.csv", "marks.csv", totalClasses);

           
            CombinedRiskStrategy riskStrategy = new CombinedRiskStrategy();
            riskStrategy.addStrategy(new LowAttendanceStrategy(75));
            riskStrategy.addStrategy(new LowMarksStrategy(40));

            ReportBuilder builder = new ReportBuilder(data)
                    .withRiskStrategy(riskStrategy);

            builder.buildCorrelationReport("correlation.txt");
            builder.buildDefaultersReport("defaulters.csv");

            System.out.println("All reports generated successfully!");

        } catch (DataMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
