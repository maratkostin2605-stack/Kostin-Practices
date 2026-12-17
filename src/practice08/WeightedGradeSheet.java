package practice08;

import java.util.Arrays;
import java.util.Locale;

public class WeightedGradeSheet extends GradeSheet {
    private double[] weights;

    public WeightedGradeSheet(String studentName, int[] grades, double[] weights) {
        super(studentName, grades);
        setWeights(weights);
    }

    public void setWeights(double[] weights) {
        int len = (grades != null) ? grades.length : 0;
        this.weights = new double[len];
        if (weights == null) {
            return;
        }
        for (int i = 0; i < len; i++) {
            this.weights[i] = (i < weights.length && weights[i] > 0.0) ? weights[i] : 1.0;
        }
    }

    public double[] getWeights() {
        double[] copy = new double[weights.length];
        for (int i = 0; i < weights.length; i++) {
            copy[i] = weights[i];
        }
        return copy;
    }

    @Override
    public double calculateScore() {
        if (grades == null || grades.length == 0 || weights == null || weights.length == 0) {
            return 0.0;
        }
        double weightedSum = 0.0;
        double weightSum = 0.0;
        int count = Math.min(grades.length, weights.length);
        for (int i = 0; i < count; i++) {
            weightedSum += grades[i] * weights[i];
            weightSum += weights[i];
        }
        if (weightSum == 0.0) {
            return 0.0;
        }
        return weightedSum / weightSum;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "WeightedGradeSheet{student='%s', grades=%s, weights=%s, weightedAvg=%.2f}",
                getStudentName(), Arrays.toString(grades), Arrays.toString(weights), calculateScore());
    }
}
