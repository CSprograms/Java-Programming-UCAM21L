// UCAM21L | Session 63 | S63W2
// Use multi-catch for bad integer or division by zero, print Invalid

public class WorkoutS63W2 {
    public static void main(String[] args) {
        try {
            System.out.println(Integer.parseInt(args[0]) / Integer.parseInt(args[1]));
        } catch (NumberFormatException | ArithmeticException ex) {
            System.out.println("Invalid");
        }
    }
}
