// UCAM21L | Session 51 | S51W2
// Use qualified name for java.util.Arrays.toString on input integers

public class WorkoutS51W2 {
    public static void main(String[] args) {
        int[] numbers = new int[args.length];
        for (int i = 0; i < args.length; i++) {
            numbers[i] = Integer.parseInt(args[i]);
        }
        System.out.println(java.util.Arrays.toString(numbers));
    }
}
