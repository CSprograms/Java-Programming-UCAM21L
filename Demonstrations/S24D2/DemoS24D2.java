// UCAM21L | Session 24 | S24D2
// Implement abstract Payment fee with fixed or percentage rule
public class DemoS24D2 {
    public static void main(String[] a) throws Exception {
        Payment p=a[0].equals("fixed")?new Fixed():new Percent();System.out.println(p.fee(Integer.parseInt(a[1])));
    }
    static abstract class Payment{abstract int fee(int x);}static class Fixed extends Payment{int fee(int x){return 5;}}static class Percent extends Payment{int fee(int x){return x/10;}}
}
