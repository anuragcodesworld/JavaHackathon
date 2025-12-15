package AttendanceDashboard;

import java.util.List;
import java.util.ArrayList;

public class CombinedRiskStrategy implements RiskStrategy {
    private List<RiskStrategy> strategies;

    public CombinedRiskStrategy() {
        this.strategies = new ArrayList<>();
    }

    public void addStrategy(RiskStrategy strategy) {
        strategies.add(strategy);
    }

    @Override
    public boolean isAtRisk(Metrics metrics) {
        for (RiskStrategy strategy : strategies) {
            if (strategy.isAtRisk(metrics)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getReason(Metrics metrics) {
        StringBuilder reason = new StringBuilder();
        for (RiskStrategy strategy : strategies) {
            if (strategy.isAtRisk(metrics)) {
                if (reason.length() > 0) reason.append("; ");
                reason.append(strategy.getReason(metrics));
            }
        }
        return reason.toString();
    }
}