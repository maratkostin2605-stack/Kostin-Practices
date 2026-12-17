package practice09;

import java.util.Locale;

public class InvestmentPortfolio {
    private final String investorName;
    private final AbstractAsset[] assets;
    private int assetCount;

    public InvestmentPortfolio(String investorName, int capacity) {
        this.investorName = (investorName == null || investorName.isBlank()) ? "Інвестор" : investorName.trim();
        this.assets = new AbstractAsset[Math.max(1, capacity)];
        this.assetCount = 0;
    }

    public boolean addAsset(AbstractAsset asset) {
        if (asset == null || assetCount >= assets.length) {
            return false;
        }
        assets[assetCount++] = asset;
        return true;
    }

    public double getTotalInvestedAmount() {
        double sum = 0.0;
        for (int i = 0; i < assetCount; i++) {
            sum += assets[i].getInvestedAmount();
        }
        return sum;
    }

    public double getTotalAnnualReturn() {
        double sum = 0.0;
        for (int i = 0; i < assetCount; i++) {
            sum += assets[i].calculateAnnualReturn();
        }
        return sum;
    }

    public double getProjectedTotalValueAfterYear() {
        return getTotalInvestedAmount() + getTotalAnnualReturn();
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "InvestmentPortfolio{investor='%s', assets=%d, invested=%.2f, annualReturn=%.2f, projectedValue=%.2f}",
                investorName, assetCount, getTotalInvestedAmount(),
                getTotalAnnualReturn(), getProjectedTotalValueAfterYear());
    }
}
