// UCAM21L | Session 61 | S61W2
// Access fixed array [10,20,30] at input index; handle invalid index

public class WorkoutS61W2 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        try {
            System.out.println(numbers[Integer.parseInt(args[0])]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("ArrayIndexOutOfBoundsException");
        }
    }
}
