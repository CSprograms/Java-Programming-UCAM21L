// UCAM21L | Session 35 | S35W1
// Replace every literal occurrence of old text with new text

public class WorkoutS35W1 {
    public static void main(String[] args) {
        String text = args[0];
        String oldText = args[1];
        String newText = args[2];
        System.out.println(text.replace(oldText, newText));
    }
}
