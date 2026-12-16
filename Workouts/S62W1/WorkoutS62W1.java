// UCAM21L | Session 62 | S62W1
// Divide integer arguments and print Error if divisor is zero

public class WorkoutS62W1 {
    public static void main(String[] args) {
        try {
            System.out.println(Integer.parseInt(args[0]) / Integer.parseInt(args[1]));
        } catch (ArithmeticException ex) {
            System.out.println("Error");
        }
    }
}
