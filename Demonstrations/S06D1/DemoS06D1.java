// UCAM21L | Session 6 | S06D1
// Evaluate a+b*c and (a+b)*c
public class DemoS06D1 {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);

        // Parentheses change which operation happens first.
        int multiplyFirst = a + b * c;
        int addFirst = (a + b) * c;
        System.out.println(multiplyFirst + " " + addFirst);
    }
}
