// UCAM21L | Session 61 | S61W1
// Distinguish valid integer input from nonnumeric input via try/catch

public class WorkoutS61W1 {
    public static void main(String[] args) {
        try {
            System.out.println(Integer.parseInt(args[0]));
        } catch (NumberFormatException ex) {
            System.out.println("NumberFormatException");
        }
    }
}
