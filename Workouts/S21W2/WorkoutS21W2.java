// UCAM21L | Session 21 | S21W2
// Extend Account with SavingsAccount interest at 5% (one decimal)

class Account {
    double balance;
}

class SavingsAccount extends Account {
    double interest() {
        return balance * 0.05;
    }
}

public class WorkoutS21W2 {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount();
        account.balance = Double.parseDouble(args[0]);
        System.out.printf(java.util.Locale.ROOT, "%.1f%n", account.interest());
    }
}
