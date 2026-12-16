// UCAM21L | Session 9 | S09W1
// Print the first n Fibonacci numbers (space separated)

public class WorkoutS09W1 {
    public static void main(String[] args) {
        int count = Integer.parseInt(args[0]);
        long first = 0;
        long second = 1;
        for (int i = 0; i < count; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(first);
            long next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }
}
