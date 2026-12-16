// UCAM21L | Session 18 | S18W1
// Use a no-arg constructor with default balance 0, or one argument to set balance

class Account {
    int balance;

    Account() {
        balance = 0;
    }

    Account(int amount) {
        balance = amount;
    }
}

public class WorkoutS18W1 {
    public static void main(String[] args) {
        Account account = args.length == 0 ? new Account() : new Account(Integer.parseInt(args[0]));
        System.out.println(account.balance);
    }
}
