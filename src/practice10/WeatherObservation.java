package practice10;

import java.util.Locale;

public class WeatherObservation implements DataExportable {
    private final String city;
    private final double tempC;
    private final int humidity;

    public WeatherObservation(String city, double tempC, int humidity) {
        this.city = (city == null || city.isBlank()) ? "Місто" : city.trim();
        this.tempC = tempC;
        this.humidity = Math.max(0, Math.min(100, humidity));
    }

    @Override
    public String toJson() {
        return String.format(Locale.US, "{\"type\":\"weather\",\"city\":\"%s\",\"tempC\":%.1f,\"humidity\":%d}",
                city, tempC, humidity);
    }

    @Override
    public String toCsvRow() {
        return String.format(Locale.US, "weather,%s,%.1f,%d", city, tempC, humidity);
    }
}
