package practice09;

import java.util.Locale;

public class Spacecraft {
    private final String shipName;
    private final double dryMassTons;
    private final AbstractThruster[] thrusters;
    private int count;

    public Spacecraft(String shipName, double dryMassTons, int capacity) {
        this.shipName = (shipName == null || shipName.isBlank()) ? "Корабель" : shipName.trim();
        this.dryMassTons = Math.max(0.1, dryMassTons);
        this.thrusters = new AbstractThruster[Math.max(1, capacity)];
        this.count = 0;
    }

    public boolean addThruster(AbstractThruster thruster) {
        if (thruster == null || count >= thrusters.length) {
            return false;
        }
        thrusters[count++] = thruster;
        return true;
    }

    public double getTotalThrustKn() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += thrusters[i].getThrustKn();
        }
        return sum;
    }

    public double getInitialAccelerationMps2() {
        double massKg = dryMassTons * 1000.0;
        double forceN = getTotalThrustKn() * 1000.0;
        return forceN / massKg;
    }

    public String getShipName() {
        return shipName;
    }

    public double getDryMassTons() {
        return dryMassTons;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "Spacecraft{name='%s', dryMass=%.2f t, thrusters=%d, totalThrust=%.2f kN, accel=%.4f m/s^2}",
                shipName, dryMassTons, count, getTotalThrustKn(), getInitialAccelerationMps2());
    }
}
