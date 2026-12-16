// UCAM21L | Session 34 | S34W2
// Find the first lexicographically smallest word among the command-line arguments, using
// compareTo (case-sensitive). Require at least one word.

public class WorkoutS34W2 {
    public static void main(String[] args) {
        String smallest = args[0];
        for (int i = 1; i < args.length; i++) {
            if (args[i].compareTo(smallest) < 0) {
                smallest = args[i];
            }
        }
        System.out.println(smallest);
    }
}
