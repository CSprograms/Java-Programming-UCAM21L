// UCAM21L | Session 10 | S10D2
// Use a do-while loop to add integers. Use break at the first negative number and print the sum before it.
public class DemoS10D2 {
    public static void main(String[] args) {
        int index = 0;
        long sum = 0;

        // A do-while loop runs at least once, so check for input first.
        if (args.length > 0) {
            do {
                int value = Integer.parseInt(args[index]);
                if (value < 0) {
                    break;
                }
                sum += value;
                index++;
            } while (index < args.length);
        }
        System.out.println(sum);
    }
}
