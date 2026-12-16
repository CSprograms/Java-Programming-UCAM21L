// UCAM21L | Session 7 | S07W2
// Check leap year using divisibility by 4, 100 and 400

public class WorkoutS07W2 {
    public static void main(String[] args) {
        int year = Integer.parseInt(args[0]);
        // Century years must also be divisible by 400.
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Leap");
        } else {
            System.out.println("Not leap");
        }
    }
}
