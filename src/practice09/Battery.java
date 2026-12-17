package practice09;

public class Battery {
    private int capacityMah;
    private int chargePercent;

    public Battery(int capacityMah, int initialChargePercent) {
        this.capacityMah = Math.max(500, capacityMah);
        this.chargePercent = Math.max(0, Math.min(100, initialChargePercent));
    }

    public void drain(int percent) {
        if (percent <= 0) {
            return;
        }
        this.chargePercent = Math.max(0, this.chargePercent - percent);
    }

    public void charge(int percent) {
        if (percent <= 0) {
            return;
        }
        this.chargePercent = Math.min(100, this.chargePercent + percent);
    }

    public int getCapacityMah() {
        return capacityMah;
    }

    public int getChargePercent() {
        return chargePercent;
    }

    @Override
    public String toString() {
        return "Battery{capacity=" + capacityMah + " mAh, charge=" + chargePercent + "%}";
    }
}
