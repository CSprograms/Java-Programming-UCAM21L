// UCAM21L | Session 5 | S05D2
// Calculate circle area with a final PI constant of 3.14
public class DemoS05D2 {
    public static void main(String[] args) {
        final double PI = 3.14;
        double radius = Double.parseDouble(args[0]);
        double area = PI * radius * radius;

        // Keep two decimal places, including for zero.
        System.out.printf(java.util.Locale.ROOT, "%.2f%n", area);
    }
}
