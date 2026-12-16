// UCAM21L | Session 4 | S04W1
// Multiply three command-line integers

public class WorkoutS04W1 {
    public static void main(String[] args) {
        int first = Integer.parseInt(args[0]);
        int second = Integer.parseInt(args[1]);
        int third = Integer.parseInt(args[2]);
        System.out.println((long) first * second * third);
    }
}
