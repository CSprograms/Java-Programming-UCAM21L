// UCAM21L | Session 4 | S04W2
// Print total and mean of two marks

public class WorkoutS04W2 {
    public static void main(String[] args) {
        int total = Integer.parseInt(args[0]) + Integer.parseInt(args[1]);
        double mean = total / 2.0;
        System.out.println(total + " " + mean);
    }
}
