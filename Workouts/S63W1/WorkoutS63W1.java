// UCAM21L | Session 63 | S63W1
// Catch bad integer and bad array index separately; array [10,20]

public class WorkoutS63W1 {
    public static void main(String[] args) {
        int[] numbers = {10, 20};
        try {
            int index = Integer.parseInt(args[0]);
            System.out.println(numbers[index]);
        } catch (NumberFormatException ex) {
            System.out.println("Bad number");
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Bad index");
        }
    }
}
