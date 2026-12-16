package calc;

public class Cube {
    public static long of(int number) {
        return Square.of(number) * number;
    }
}
