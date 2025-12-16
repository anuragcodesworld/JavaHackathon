package AttendanceDashboard;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        try {
            int totalClasses = 100; 

          
            Map<Student, Metrics> data1 = Analyzer.loadData(
                    "dataset1/attendance.csv", "dataset1/marks.csv", totalClasses);
            Map<Student, Metrics> data2 = Analyzer.loadData(
                    "dataset2/attendance.csv", "dataset2/marks.csv", totalClasses);
            Map<Student, Metrics> data3 = Analyzer.loadData(
                    "dataset3/attendance.csv", "dataset3/marks.csv", totalClasses);
            Map<Student, Metrics> data4 = Analyzer.loadData(
                    "dataset4/attendance.csv", "dataset4/marks.csv", totalClasses);

           
            Map<Student, Metrics>[] datasets = new Map[]{data1, data2, data3, data4};

            
            String[] scenarioNames = {
                    "Good Attendance / Good Marks",
                    "Good Attendance / Bad Marks",
                    "Bad Attendance / Bad Marks",
                    "Bad Attendance / Good Marks"
            };

            
            CombinedRiskStrategy riskStrategy = new CombinedRiskStrategy();
            riskStrategy.addStrategy(new LowAttendanceStrategy(75));
            riskStrategy.addStrategy(new LowMarksStrategy(40));

            
            for (int i = 0; i < datasets.length; i++) {
                System.out.println("\n=== Scenario: " + scenarioNames[i] + " ===\n");

                ReportBuilder builder = new ReportBuilder(datasets[i])
                        .withRiskStrategy(riskStrategy);

                builder.buildCorrelationReport();
                builder.buildDefaultersReport();

                System.out.println("\n----------------------------------------");
            }

            System.out.println("\nAll reports displayed successfully in CLI!");

        } catch (DataMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
