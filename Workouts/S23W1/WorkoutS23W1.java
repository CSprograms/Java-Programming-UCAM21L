// UCAM21L | Session 23 | S23W1
// Use a final class Tax with 10 percent rate; compute integer tax for multiples of 10

final class Tax {
    static final int RATE = 10;

    static long calculate(int amount) {
        return (long) amount * RATE / 100;
    }
}

public class WorkoutS23W1 {
    public static void main(String[] args) {
        System.out.println(Tax.calculate(Integer.parseInt(args[0])));
    }
}
