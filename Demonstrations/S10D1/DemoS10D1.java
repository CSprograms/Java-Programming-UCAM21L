// UCAM21L | Session 10 | S10D1
// For each limit, sum the odd numbers from 1 to that limit using nested loops and continue. Separate sums with spaces.
public class DemoS10D1 {
    public static void main(String[] args) {
        // Start a fresh sum for every command-line limit.
        for (int index = 0; index < args.length; index++) {
            int limit = Integer.parseInt(args[index]);
            long sum = 0;
            for (long number = 1; number <= limit; number++) {
                if (number % 2 == 0) {
                    continue;
                }
                sum += number;
            }
            if (index > 0) {
                System.out.print(" ");
            }
            System.out.print(sum);
        }
        System.out.println();
    }
}
