package AttendanceDashboard;

public interface RiskStrategy {
    boolean isAtRisk(Metrics metrics);
    String getReason(Metrics metrics);
}