// UCAM21L | Session 9 | S09D2
// Calculate factorial for 0 to 12 using while
public class DemoS09D2 {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);
        // The initial product also gives 0! = 1.
        int factorial = 1;
        while (number > 1) {
            factorial *= number;
            number--;
        }
        System.out.println(factorial);
    }
}
