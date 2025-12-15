package AttendanceDashboard;

import java.util.Map;

public abstract class AbstractReport {
    protected Map<Student, Metrics> data;

    public AbstractReport(Map<Student, Metrics> data) {
        this.data = data;
    }

    public abstract void generate(String filename) throws Exception;
}