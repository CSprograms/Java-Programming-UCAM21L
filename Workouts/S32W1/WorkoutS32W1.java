// UCAM21L | Session 32 | S32W1
// Find minimum value in a nonempty array

public class WorkoutS32W1 {
    public static void main(String[] args) {
        int[] numbers = new int[args.length];
        for (int i = 0; i < args.length; i++) {
            numbers[i] = Integer.parseInt(args[i]);
        }
        int minimum = numbers[0];
        for (int number : numbers) {
            if (number < minimum) minimum = number;
        }
        System.out.println(minimum);
    }
}
