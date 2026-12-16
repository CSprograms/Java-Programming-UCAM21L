// UCAM21L | Session 19 | S19W1
// Overload max for two and three integers

class Comparison {
    int max(int a, int b) {
        return a > b ? a : b;
    }

    int max(int a, int b, int c) {
        return max(max(a, b), c);
    }
}

public class WorkoutS19W1 {
    public static void main(String[] args) {
        Comparison comparison = new Comparison();
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        if (args.length == 2) {
            System.out.println(comparison.max(a, b));
        } else {
            System.out.println(comparison.max(a, b, Integer.parseInt(args[2])));
        }
    }
}
