package practice09;

import java.util.Locale;

public class CryptoVault {
    private final String walletAddress;
    private String secretRecoveryPhrase;
    private double btcBalance;
    private boolean locked;

    public CryptoVault(String walletAddress, String secretRecoveryPhrase, double initialBtc) {
        this.walletAddress = walletAddress;
        this.secretRecoveryPhrase = secretRecoveryPhrase;
        this.btcBalance = Math.max(0.0, initialBtc);
        this.locked = true;
    }

    public boolean unlock(String phrase) {
        if (phrase != null && phrase.equals(this.secretRecoveryPhrase)) {
            this.locked = false;
            return true;
        }
        return false;
    }

    public void lock() {
        this.locked = true;
    }

    public boolean sendBtc(double amount, String destination) {
        if (locked || amount <= 0.0 || btcBalance < amount || destination == null || destination.isBlank()) {
            return false;
        }
        btcBalance -= amount;
        return true;
    }

    public String getWalletAddress() {
        return walletAddress;
    }

    public double getBtcBalance() {
        return btcBalance;
    }

    public boolean isLocked() {
        return locked;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CryptoVault{address='%s', locked=%s, btcBalance=%.6f}",
                walletAddress, locked, btcBalance);
    }
}
