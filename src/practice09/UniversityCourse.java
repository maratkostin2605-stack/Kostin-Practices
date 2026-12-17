package practice09;

import java.util.Locale;

public class UniversityCourse {
    private final String courseTitle;
    private final CourseModule[] modules;
    private int moduleCount;

    public UniversityCourse(String courseTitle, int capacity) {
        this.courseTitle = (courseTitle == null || courseTitle.isBlank()) ? "Курс" : courseTitle.trim();
        this.modules = new CourseModule[Math.max(1, capacity)];
        this.moduleCount = 0;
    }

    public boolean addModule(CourseModule module) {
        if (module == null || moduleCount >= modules.length) {
            return false;
        }
        modules[moduleCount++] = module;
        return true;
    }

    public int getTotalHours() {
        int sum = 0;
        for (int i = 0; i < moduleCount; i++) {
            sum += modules[i].getTotalHours();
        }
        return sum;
    }

    public double getEctsCredits() {
        return getTotalHours() / 30.0;
    }

    public double getTotalMaxScore() {
        double sum = 0.0;
        for (int i = 0; i < moduleCount; i++) {
            sum += modules[i].getMaxScore();
        }
        return sum;
    }

    public boolean isMaxScoreExactly100() {
        return Math.abs(getTotalMaxScore() - 100.0) < 1e-6;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "UniversityCourse{title='%s', modules=%d, totalHours=%d, ects=%.2f, totalMaxScore=%.1f, scoreIs100=%s}",
                courseTitle, moduleCount, getTotalHours(), getEctsCredits(), getTotalMaxScore(), isMaxScoreExactly100());
    }
}
