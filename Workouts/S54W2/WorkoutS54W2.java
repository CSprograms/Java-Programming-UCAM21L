// UCAM21L | Session 54 | S54W2
// Add public Tax class to existing finance package; return 5 percent (amount multiple of 20)
import finance.Tax;

public class WorkoutS54W2 {
    public static void main(String[] args) {
        System.out.println(Tax.calculate(Integer.parseInt(args[0])));
    }
}
