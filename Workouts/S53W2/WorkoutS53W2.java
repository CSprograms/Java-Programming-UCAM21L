// UCAM21L | Session 53 | S53W2
// Use public setter and getter in a package class to reject negative balance
import bank.Account;

public class WorkoutS53W2 {
    public static void main(String[] args) {
        Account account = new Account();
        account.setBalance(Integer.parseInt(args[0]));
        System.out.println(account.getBalance());
    }
}
