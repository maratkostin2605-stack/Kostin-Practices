package practice09;

public class PlasticCard {
    private final String cardNumber;
    private final String expiryDate;
    private boolean blocked;
    private final BankAccount linkedAccount;

    public PlasticCard(String cardNumber, String expiryDate, BankAccount linkedAccount) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.blocked = false;
        this.linkedAccount = linkedAccount;
    }

    public boolean payAtTerminal(double amount) {
        if (blocked || linkedAccount == null) {
            return false;
        }
        return linkedAccount.withdraw(amount);
    }

    public void block() {
        this.blocked = true;
    }

    public void unblock() {
        this.blocked = false;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public BankAccount getLinkedAccount() {
        return linkedAccount;
    }

    @Override
    public String toString() {
        return "PlasticCard{number='" + cardNumber + "', exp='" + expiryDate +
                "', blocked=" + blocked + ", account=" + linkedAccount + "}";
    }
}
