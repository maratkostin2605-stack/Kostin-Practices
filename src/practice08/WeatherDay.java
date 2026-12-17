package practice08;

import java.util.Arrays;
import java.util.Locale;

public class WeatherDay {
    private String date;
    private double[] hourlyTemps;

    public WeatherDay(String date, double[] hourlyTemps) {
        this.date = date;
        setHourlyTemps(hourlyTemps);
    }

    public String getDate() {
        return date;
    }

    public double[] getHourlyTemps() {
        if (hourlyTemps == null) {
            return new double[0];
        }
        double[] copy = new double[hourlyTemps.length];
        for (int i = 0; i < hourlyTemps.length; i++) {
            copy[i] = hourlyTemps[i];
        }
        return copy;
    }

    public void setHourlyTemps(double[] temps) {
        if (temps == null) {
            this.hourlyTemps = new double[0];
            return;
        }
        this.hourlyTemps = new double[temps.length];
        for (int i = 0; i < temps.length; i++) {
            this.hourlyTemps[i] = temps[i];
        }
    }

    public double getMinTemp() {
        if (hourlyTemps == null || hourlyTemps.length == 0) {
            return 0.0;
        }
        double min = hourlyTemps[0];
        for (int i = 1; i < hourlyTemps.length; i++) {
            if (hourlyTemps[i] < min) {
                min = hourlyTemps[i];
            }
        }
        return min;
    }

    public double getMaxTemp() {
        if (hourlyTemps == null || hourlyTemps.length == 0) {
            return 0.0;
        }
        double max = hourlyTemps[0];
        for (int i = 1; i < hourlyTemps.length; i++) {
            if (hourlyTemps[i] > max) {
                max = hourlyTemps[i];
            }
        }
        return max;
    }

    public double getAverageTemp() {
        if (hourlyTemps == null || hourlyTemps.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double temp : hourlyTemps) {
            sum += temp;
        }
        return sum / hourlyTemps.length;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Дата: %s | Температури: %s | Середня: %.2f°C",
                date, Arrays.toString(hourlyTemps), getAverageTemp());
    }
}
