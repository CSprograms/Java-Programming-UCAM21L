// UCAM21L | Session 10 | S10W1
// Print multiplication table of x up to n, space separated

public class WorkoutS10W1 {
    public static void main(String[] args) {
        int x = Integer.parseInt(args[0]);
        int n = Integer.parseInt(args[1]);
        for (int i = 1; i <= n; i++) {
            if (i > 1) System.out.print(" ");
            System.out.print((long) x * i);
        }
        System.out.println();
    }
}
