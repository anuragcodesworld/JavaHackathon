package AttendanceDashboard;

public class LowMarksStrategy implements RiskStrategy {
    private double threshold;

    public LowMarksStrategy(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean isAtRisk(Metrics metrics) {
        return metrics.getMarks() < threshold;
    }

    @Override
    public String getReason(Metrics metrics) {
        return "Low marks: " + metrics.getMarks();
    }
}