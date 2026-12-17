package practice08;

import java.util.Locale;

public class VipTicket extends Ticket {
    private boolean includesBackstage;
    private double loungeFee;

    public VipTicket(String eventName, double basePrice, boolean includesBackstage, double loungeFee) {
        super(eventName, basePrice);
        this.includesBackstage = includesBackstage;
        this.loungeFee = Math.max(0.0, loungeFee);
    }

    @Override
    public double getFinalPrice() {
        return super.getFinalPrice() + loungeFee;
    }

    public boolean isIncludesBackstage() {
        return includesBackstage;
    }

    public double getLoungeFee() {
        return loungeFee;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "VipTicket{%s, backstage=%s, loungeFee=%.2f, finalPrice=%.2f}",
                super.toString(), includesBackstage, loungeFee, getFinalPrice());
    }
}
