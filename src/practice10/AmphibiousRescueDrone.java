package practice10;

import java.util.Locale;

public class AmphibiousRescueDrone implements Flyable, Swimmable, GpsTrackable {
    private final String model;
    private final double maxAltitude;
    private final double maxDepth;
    private String coordinates;
    private double currentDepth;

    public AmphibiousRescueDrone(String model, double maxAltitude, double maxDepth, String coordinates) {
        this.model = (model == null || model.isBlank()) ? "AquaSky-1" : model.trim();
        this.maxAltitude = Math.max(0.0, maxAltitude);
        this.maxDepth = Math.max(0.0, maxDepth);
        this.coordinates = (coordinates == null || coordinates.isBlank()) ? "50.4501, 30.5234" : coordinates.trim();
        this.currentDepth = 0.0;
    }

    @Override
    public void takeOff() {
        this.currentDepth = 0.0;
        System.out.printf(Locale.US, "    %s злетів (макс. висота %.1f м)%n", model, maxAltitude);
    }

    @Override
    public double getMaxAltitude() {
        return maxAltitude;
    }

    @Override
    public void dive(double depthMeters) {
        this.currentDepth = Math.max(0.0, Math.min(maxDepth, depthMeters));
        System.out.printf(Locale.US, "    %s занурився на %.1f м (макс. глибина %.1f м)%n",
                model, currentDepth, maxDepth);
    }

    @Override
    public double getMaxDepth() {
        return maxDepth;
    }

    @Override
    public String getCoordinates() {
        return coordinates;
    }
}
