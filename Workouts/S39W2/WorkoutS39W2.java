// UCAM21L | Session 39 | S39W2
// Insert new word at index 0 (arg0 new word)
import java.util.Vector;

public class WorkoutS39W2 {
    public static void main(String[] args) {
        Vector<String> words = new Vector<>();
        for (int i = 1; i < args.length; i++) {
            words.add(args[i]);
        }
        words.add(0, args[0]);
        System.out.println(words);
    }
}
