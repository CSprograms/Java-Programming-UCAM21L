// UCAM21L | Session 38 | S38W1
// Count vowels in a word, case-insensitive

public class WorkoutS38W1 {
    public static void main(String[] args) {
        String word = args[0];
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            if ("aeiouAEIOU".indexOf(word.charAt(i)) >= 0) {
                count++;
            }
        }
        System.out.println(count);
    }
}
