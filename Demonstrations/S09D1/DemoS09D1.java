// UCAM21L | Session 9 | S09D1
// Use a for loop to display a countdown from a nonnegative integer to 1; print one space-separated line (0 produces an empty line).
public class DemoS09D1 {
    public static void main(String[] args) {
        int start = Integer.parseInt(args[0]);
        for (int number = start; number >= 1; number--) {
            if (number < start) {
                System.out.print(" ");
            }
            System.out.print(number);
        }
        // A start value of zero produces an empty line.
        System.out.println();
    }
}
