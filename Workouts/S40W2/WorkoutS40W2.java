// UCAM21L | Session 40 | S40W2
// Find first exact match for search word (arg0 key)

public class WorkoutS40W2 {
    public static void main(String[] args) {
        String key = args[0];
        int position = -1;
        for (int i = 1; i < args.length; i++) {
            if (args[i].equals(key)) {
                // The first word after the key occupies position zero.
                position = i - 1;
                break;
            }
        }
        System.out.println(position);
    }
}
