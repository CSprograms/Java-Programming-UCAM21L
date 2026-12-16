// UCAM21L | Session 49 | S49W2
// Use java.util.Arrays.binarySearch to locate a key in a sorted integer array. First argument
// is the key; the remaining values are sorted distinct integers. Print the returned index (or
// the negative insertion-point encoding).
import java.util.Arrays;

public class WorkoutS49W2 {
    public static void main(String[] args) {
        int key = Integer.parseInt(args[0]);
        int[] values = new int[args.length - 1];
        for (int i = 1; i < args.length; i++) {
            values[i - 1] = Integer.parseInt(args[i]);
        }
        // A missing key returns -(insertion point) - 1.
        System.out.println(Arrays.binarySearch(values, key));
    }
}
