// UCAM21L | Session 36 | S36W1
// Insert a word at index 1 using StringBuffer

public class WorkoutS36W1 {
    public static void main(String[] args) {
        StringBuffer text = new StringBuffer(args[0]);
        text.insert(1, args[1]);
        System.out.println(text);
    }
}
