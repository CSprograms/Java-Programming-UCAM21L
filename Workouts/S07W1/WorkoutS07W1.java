// UCAM21L | Session 7 | S07W1
// Determine whether a supplied integer is divisible by both 2 and 3, either 2 or 3, or
// neither; print both, either or neither (lowercase).

public class WorkoutS07W1 {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);
        boolean even = number % 2 == 0;
        boolean multipleOfThree = number % 3 == 0;
        if (even && multipleOfThree) {
            System.out.println("both");
        } else if (even || multipleOfThree) {
            System.out.println("either");
        } else {
            System.out.println("neither");
        }
    }
}
