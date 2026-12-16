// UCAM21L | Session 62 | S62W2
// Access array [5,10] and print Invalid for invalid index

public class WorkoutS62W2 {
    public static void main(String[] args) {
        int[] numbers = {5, 10};
        try {
            System.out.println(numbers[Integer.parseInt(args[0])]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Invalid");
        }
    }
}
