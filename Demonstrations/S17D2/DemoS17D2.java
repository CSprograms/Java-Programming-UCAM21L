// UCAM21L | Session 17 | S17D2
// Access a private account balance through deposit and getBalance
public class DemoS17D2 {
    public static void main(String[] a) throws Exception {
        Account x=new Account();x.deposit(Integer.parseInt(a[0]));x.deposit(Integer.parseInt(a[1]));System.out.println(x.getBalance());
    }
    static class Account{private int balance;void deposit(int v){balance+=v;}int getBalance(){return balance;}}
}
