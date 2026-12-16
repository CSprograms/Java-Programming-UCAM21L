// UCAM21L | Session 37 | S37W2
// Check whether Vector contains a word (first argument key)
import java.util.Vector;

public class WorkoutS37W2 {
    public static void main(String[] args) {
        Vector<String> words = new Vector<>();
        for (int i = 1; i < args.length; i++) {
            words.add(args[i]);
        }
        System.out.println(words.contains(args[0]));
    }
}
