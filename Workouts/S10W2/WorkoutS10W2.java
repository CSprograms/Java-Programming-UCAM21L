// UCAM21L | Session 10 | S10W2
// Check primality using a loop and early break

public class WorkoutS10W2 {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);
        boolean prime = number >= 2;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                prime = false;
                break;
            }
        }
        System.out.println(prime ? "Prime" : "Not prime");
    }
}
