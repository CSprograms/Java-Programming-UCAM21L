// UCAM21L | Session 25 | S25W2
// Declare a package-private method that returns triple input (same package)

class Calculator {
    // No access modifier gives package access.
    int triple(int number) {
        return number * 3;
    }
}

public class WorkoutS25W2 {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.triple(Integer.parseInt(args[0])));
    }
}
