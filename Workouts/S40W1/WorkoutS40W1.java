// UCAM21L | Session 40 | S40W1
// Count strings of length at least three

public class WorkoutS40W1 {
    public static void main(String[] args) {
        int count = 0;
        for (String word : args) {
            if (word.length() >= 3) count++;
        }
        System.out.println(count);
    }
}
