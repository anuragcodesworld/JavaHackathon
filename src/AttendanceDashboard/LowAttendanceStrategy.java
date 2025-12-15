package AttendanceDashboard;

public class LowAttendanceStrategy implements RiskStrategy {
    private double threshold; // e.g., 75%

    public LowAttendanceStrategy(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean isAtRisk(Metrics metrics) {
        return metrics.getAttendancePercentage() < threshold;
    }

    @Override
    public String getReason(Metrics metrics) {
        return "Low attendance: " + String.format("%.2f", metrics.getAttendancePercentage()) + "%";
    }
}