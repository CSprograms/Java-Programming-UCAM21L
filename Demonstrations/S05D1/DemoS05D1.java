// UCAM21L | Session 5 | S05D1
// Convert a decimal number to int by casting
public class DemoS05D1 {
    public static void main(String[] args) {
        double value = Double.parseDouble(args[0]);
        // Casting drops the fractional part towards zero.
        int wholePart = (int) value;
        System.out.println(wholePart);
    }
}
