package practice10;

import java.util.Locale;

public class StudentGradeRecord implements DataExportable {
    private final String name;
    private final int group;
    private final double gpa;

    public StudentGradeRecord(String name, int group, double gpa) {
        this.name = (name == null || name.isBlank()) ? "Студент" : name.trim();
        this.group = group;
        this.gpa = Math.max(0.0, gpa);
    }

    @Override
    public String toJson() {
        return String.format(Locale.US, "{\"type\":\"student\",\"name\":\"%s\",\"group\":%d,\"gpa\":%.2f}",
                name, group, gpa);
    }

    @Override
    public String toCsvRow() {
        return String.format(Locale.US, "student,%s,%d,%.2f", name, group, gpa);
    }
}
