package practice07;

public class ClientAccount {
    private String iban;
    private String owner;
    private double balance;

    public ClientAccount(String iban, String owner, double balance) {
        this.iban = iban;
        this.owner = owner;
        this.balance = Math.max(0.0, balance);
    }

    public boolean transferTo(ClientAccount recipient, double amount) {
        if (recipient == null || recipient == this) {
            return false;
        }
        if (amount <= 0.0 || this.balance < amount) {
            return false;
        }
        this.balance -= amount;
        recipient.balance += amount;
        return true;
    }

    public void printAccount() {
        System.out.println("Рахунок [" + iban + "] | Власник: " + owner +
                " | Баланс: " + balance + " грн");
    }

    public String getIban() {
        return iban;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }
}
