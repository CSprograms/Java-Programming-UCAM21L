// UCAM21L | Session 9 | S09W2
// Reverse a nonnegative integer using while

public class WorkoutS09W2 {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);
        long reversed = 0;
        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        System.out.println(reversed);
    }
}
