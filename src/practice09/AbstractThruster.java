package practice09;

import java.util.Locale;

public abstract class AbstractThruster {
    private final String thrusterId;

    public AbstractThruster(String thrusterId) {
        this.thrusterId = (thrusterId == null || thrusterId.isBlank()) ? "THR-0" : thrusterId.trim();
    }

    public abstract double getThrustKn();

    public abstract double getFuelBurnRate();

    public String getThrusterId() {
        return thrusterId;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "id='%s', thrust=%.2f kN, burn=%.2f kg/s",
                thrusterId, getThrustKn(), getFuelBurnRate());
    }
}
