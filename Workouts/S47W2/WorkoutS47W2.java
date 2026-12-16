// UCAM21L | Session 47 | S47W2
// Implement Deposit and Withdraw interfaces; apply both to balance

interface Deposit {
    void deposit(int amount);
}

interface Withdraw {
    void withdraw(int amount);
}

class Account implements Deposit, Withdraw {
    private int balance;

    Account(int balance) { this.balance = balance; }

    public void deposit(int amount) { balance += amount; }
    public void withdraw(int amount) { balance -= amount; }
    public int getBalance() { return balance; }
}

public class WorkoutS47W2 {
    public static void main(String[] args) {
        Account account = new Account(Integer.parseInt(args[0]));
        account.deposit(Integer.parseInt(args[1]));
        account.withdraw(Integer.parseInt(args[2]));
        System.out.println(account.getBalance());
    }
}
