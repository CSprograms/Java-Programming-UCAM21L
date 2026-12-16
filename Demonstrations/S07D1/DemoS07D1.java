// UCAM21L | Session 7 | S07D1
// Check odd or even using if-else
public class DemoS07D1 {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);
        if (number % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}
