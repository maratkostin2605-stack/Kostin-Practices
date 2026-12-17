package practice08;

import java.util.Locale;

public class StudentUser extends User {
    private String groupCode;
    private double gpa;

    public StudentUser(int id, String email, String groupCode, double gpa) {
        super(id, email);
        this.groupCode = groupCode;
        this.gpa = Math.max(0.0, Math.min(100.0, gpa));
    }

    public String getGroupCode() {
        return groupCode;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "StudentUser{%s, group='%s', gpa=%.2f}",
                super.toString(), groupCode, gpa);
    }
}
