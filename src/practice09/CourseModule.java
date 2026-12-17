package practice09;

import java.util.Locale;

public class CourseModule {
    private final String topic;
    private final int lectureHours;
    private final int practiceHours;
    private final double maxScore;

    public CourseModule(String topic, int lectureHours, int practiceHours, double maxScore) {
        this.topic = (topic == null || topic.isBlank()) ? "Модуль" : topic.trim();
        this.lectureHours = Math.max(0, lectureHours);
        this.practiceHours = Math.max(0, practiceHours);
        this.maxScore = Math.max(0.0, maxScore);
    }

    public int getTotalHours() {
        return lectureHours + practiceHours;
    }

    public String getTopic() {
        return topic;
    }

    public int getLectureHours() {
        return lectureHours;
    }

    public int getPracticeHours() {
        return practiceHours;
    }

    public double getMaxScore() {
        return maxScore;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CourseModule{topic='%s', hours=%d (lec=%d, prac=%d), maxScore=%.1f}",
                topic, getTotalHours(), lectureHours, practiceHours, maxScore);
    }
}
