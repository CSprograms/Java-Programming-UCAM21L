// UCAM21L | Session 64 | S64W2
// Method declares throws Exception for a negative integer; caller catches it

class Validator {
    static int nonnegative(int value) throws Exception {
        if (value < 0) {
            throw new Exception("Negative");
        }
        return value;
    }
}

public class WorkoutS64W2 {
    public static void main(String[] args) {
        try {
            System.out.println(Validator.nonnegative(Integer.parseInt(args[0])));
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}
