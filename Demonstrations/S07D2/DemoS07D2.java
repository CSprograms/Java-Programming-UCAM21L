// UCAM21L | Session 7 | S07D2
// Use nested if-else statements to classify an integer as positive, zero or negative.
public class DemoS07D2 {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);

        // Test for zero only in the nonnegative branch.
        if (number >= 0) {
            if (number == 0) {
                System.out.println("Zero");
            } else {
                System.out.println("Positive");
            }
        } else {
            System.out.println("Negative");
        }
    }
}
