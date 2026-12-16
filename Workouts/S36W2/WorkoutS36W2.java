// UCAM21L | Session 36 | S36W2
// Delete first character using StringBuffer

public class WorkoutS36W2 {
    public static void main(String[] args) {
        StringBuffer text = new StringBuffer(args[0]);
        text.deleteCharAt(0);
        System.out.println(text);
    }
}
