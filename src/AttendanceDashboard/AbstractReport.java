package AttendanceDashboard;

import java.util.Map;

public abstract class AbstractReport {
    protected Map<Student, Metrics> data;

    public AbstractReport(Map<Student, Metrics> data) {
        this.data = data;
    }

    // CLI-based report generation (no file output)
    public abstract void generate() throws Exception;
}
