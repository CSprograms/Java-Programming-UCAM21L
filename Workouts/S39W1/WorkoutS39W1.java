// UCAM21L | Session 39 | S39W1
// Find first index of a word in Vector (arg0 key)
import java.util.Vector;

public class WorkoutS39W1 {
    public static void main(String[] args) {
        Vector<String> words = new Vector<>();
        for (int i = 1; i < args.length; i++) {
            words.add(args[i]);
        }
        System.out.println(words.indexOf(args[0]));
    }
}
