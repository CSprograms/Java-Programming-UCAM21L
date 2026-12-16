// UCAM21L | Session 31 | S31W2
// Find arithmetic mean of nonempty integer array (one decimal)

public class WorkoutS31W2 {
    public static void main(String[] args) {
        int[] numbers = new int[args.length];
        for (int i = 0; i < args.length; i++) {
            numbers[i] = Integer.parseInt(args[i]);
        }
        long total = 0;
        for (int number : numbers) {
            total += number;
        }
        double mean = (double) total / numbers.length;
        System.out.printf(java.util.Locale.ROOT, "%.1f%n", mean);
    }
}
