package practice08;

import java.util.Arrays;
import java.util.Locale;

public class GradeSheet {
    private String studentName;
    protected int[] grades;

    public GradeSheet(String studentName, int[] grades) {
        this.studentName = studentName;
        setGrades(grades);
    }

    public void setGrades(int[] grades) {
        if (grades == null) {
            this.grades = new int[0];
            return;
        }
        this.grades = new int[grades.length];
        for (int i = 0; i < grades.length; i++) {
            this.grades[i] = grades[i];
        }
    }

    public int[] getGrades() {
        int[] copy = new int[grades.length];
        for (int i = 0; i < grades.length; i++) {
            copy[i] = grades[i];
        }
        return copy;
    }

    public String getStudentName() {
        return studentName;
    }

    public double calculateScore() {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "GradeSheet{student='%s', grades=%s, avg=%.2f}",
                studentName, Arrays.toString(grades), calculateScore());
    }
}
