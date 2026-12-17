package practice08;

import java.util.Locale;

public class CardWallet {
    private String cardNumber;
    private String pinCode;
    private double balance;

    public CardWallet(String cardNumber, String pinCode, double balance) {
        this.cardNumber = cardNumber;
        this.pinCode = pinCode;
        this.balance = Math.max(0.0, balance);
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = Math.max(0.0, balance);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || newPin == null || newPin.isBlank()) {
            return false;
        }
        if (oldPin.equals(this.pinCode)) {
            this.pinCode = newPin;
            return true;
        }
        return false;
    }

    private String maskCard() {
        if (cardNumber == null) {
            return "**** **** **** ****";
        }
        String digits = cardNumber.replaceAll("\\D", "");
        if (digits.length() < 4) {
            return "****";
        }
        return "**** **** **** " + digits.substring(digits.length() - 4);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CardWallet{card='%s', balance=%.2f UAH}",
                maskCard(), balance);
    }
}
