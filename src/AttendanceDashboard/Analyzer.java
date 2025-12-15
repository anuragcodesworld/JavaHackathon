package AttendanceDashboard;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class Analyzer {
    public static Map<Student, Metrics> loadData(String attendanceFile, String marksFile, int totalClasses) throws Exception {
        Map<String, Integer> attendanceMap = new HashMap<>();
        Map<String, Double> marksMap = new HashMap<>();
        Map<String, String> nameMap = new HashMap<>();

        // Load attendance
        try (BufferedReader br = new BufferedReader(new FileReader(attendanceFile))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    int attended = Integer.parseInt(parts[2].trim());
                    attendanceMap.put(id, attended);
                    nameMap.put(id, name);
                }
            }
        }

        // Load marks
        try (BufferedReader br = new BufferedReader(new FileReader(marksFile))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String id = parts[0].trim();
                    double marks = Double.parseDouble(parts[1].trim());
                    marksMap.put(id, marks);
                }
            }
        }

        // Join data
        Map<Student, Metrics> result = new HashMap<>();
        for (String id : nameMap.keySet()) {
            if (!attendanceMap.containsKey(id) || !marksMap.containsKey(id)) {
                throw new DataMismatchException("Student " + id + " missing in one file");
            }
            Student student = new Student(id, nameMap.get(id));
            Metrics metrics = new Metrics(totalClasses, attendanceMap.get(id), marksMap.get(id));
            result.put(student, metrics);
        }
        return result;
    }
}