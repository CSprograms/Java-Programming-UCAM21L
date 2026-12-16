// UCAM21L | Session 64 | S64W1
// Define checked InvalidLengthException storing actual and required lengths. Raise it when
// the supplied word has fewer than 3 characters; print Too short: actual/3 or Accepted.

class InvalidLengthException extends Exception {
    final int actual;
    final int required;

    InvalidLengthException(int actual, int required) {
        this.actual = actual;
        this.required = required;
    }
}

public class WorkoutS64W1 {
    public static void main(String[] args) {
        int required = 3;
        int actual = args[0].length();
        try {
            if (actual < required) {
                throw new InvalidLengthException(actual, required);
            }
            System.out.println("Accepted");
        } catch (InvalidLengthException ex) {
            System.out.println("Too short: " + ex.actual + "/" + ex.required);
        }
    }
}
