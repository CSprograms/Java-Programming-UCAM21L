package bank;

public class Account {
    private int balance;

    public void setBalance(int amount) {
        if (amount >= 0) {
            balance = amount;
        }
    }

    public int getBalance() {
        return balance;
    }
}
