// UCAM21L | Session 6 | S06D2
// Print quotient and remainder for positive divisor
public class DemoS06D2 {
    public static void main(String[] args) {
        int dividend = Integer.parseInt(args[0]);
        int divisor = Integer.parseInt(args[1]);

        int quotient = dividend / divisor;
        int remainder = dividend % divisor;
        System.out.println(quotient + " " + remainder);
    }
}
