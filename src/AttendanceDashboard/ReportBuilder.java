package AttendanceDashboard;

import java.util.Map;

public class ReportBuilder {
    private Map<Student, Metrics> data;
    private RiskStrategy riskStrategy;

    public ReportBuilder(Map<Student, Metrics> data) {
        this.data = data;
    }

    public ReportBuilder withRiskStrategy(RiskStrategy strategy) {
        this.riskStrategy = strategy;
        return this;
    }

    public void buildCorrelationReport(String filename) throws Exception {
        AbstractReport report = new CorrelationReport(data);
        report.generate(filename);
        System.out.println("Generated: " + filename);
    }

    public void buildDefaultersReport(String filename) throws Exception {
        if (riskStrategy == null) {
            System.out.println("Risk strategy not set!");
            return;
        }
        AbstractReport report = new DefaultersReport(data, riskStrategy);
        report.generate(filename);
        System.out.println("Generated: " + filename);
    }
}