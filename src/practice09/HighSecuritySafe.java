package practice09;

import java.util.Locale;

public class HighSecuritySafe {
    private int pinCode;
    private double storedCash;
    private int failedAttempts;
    private boolean permanentlyBlocked;

    public HighSecuritySafe(int pinCode, double initialCash) {
        this.pinCode = pinCode;
        this.storedCash = Math.max(0.0, initialCash);
        this.failedAttempts = 0;
        this.permanentlyBlocked = false;
    }

    private boolean checkAccess(int enteredPin) {
        if (permanentlyBlocked) {
            return false;
        }
        if (enteredPin != pinCode) {
            failedAttempts++;
            if (failedAttempts >= 3) {
                permanentlyBlocked = true;
            }
            return false;
        }
        failedAttempts = 0;
        return true;
    }

    public boolean putCash(int pin, double amount) {
        if (!checkAccess(pin) || amount <= 0.0) {
            return false;
        }
        storedCash += amount;
        return true;
    }

    public boolean takeCash(int pin, double amount) {
        if (!checkAccess(pin) || amount <= 0.0 || storedCash < amount) {
            return false;
        }
        storedCash -= amount;
        return true;
    }

    public double getStoredCash() {
        return storedCash;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public boolean isPermanentlyBlocked() {
        return permanentlyBlocked;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "HighSecuritySafe{cash=%.2f, failedAttempts=%d, blocked=%s}",
                storedCash, failedAttempts, permanentlyBlocked);
    }
}
