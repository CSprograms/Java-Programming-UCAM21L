// UCAM21L | Session 32 | S32W2
// Count occurrences of key; first argument key

public class WorkoutS32W2 {
    public static void main(String[] args) {
        int key = Integer.parseInt(args[0]);
        int[] values = new int[args.length - 1];
        for (int i = 1; i < args.length; i++) {
            values[i - 1] = Integer.parseInt(args[i]);
        }
        int count = 0;
        for (int value : values) {
            if (value == key) count++;
        }
        System.out.println(count);
    }
}
