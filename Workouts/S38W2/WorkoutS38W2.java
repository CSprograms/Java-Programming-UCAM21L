// UCAM21L | Session 38 | S38W2
// Check whether string is palindrome (case-sensitive)

public class WorkoutS38W2 {
    public static void main(String[] args) {
        String word = args[0];
        String reversed = new StringBuffer(word).reverse().toString();
        System.out.println(word.equals(reversed));
    }
}
