// UCAM21L | Session 37 | S37W1
// Add integers to Vector and print last element
import java.util.Vector;

public class WorkoutS37W1 {
    public static void main(String[] args) {
        Vector<Integer> numbers = new Vector<>();
        for (String value : args) {
            numbers.add(Integer.parseInt(value));
        }
        System.out.println(numbers.lastElement());
    }
}
