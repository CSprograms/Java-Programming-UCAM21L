// UCAM21L | Session 8 | S08D1
// Grade marks: A >= 80, B >= 60, C >= 40, else F
public class DemoS08D1 {
    public static void main(String[] args) {
        int mark = Integer.parseInt(args[0]);

        // Test the highest threshold first.
        if (mark >= 80) {
            System.out.println("A");
        } else if (mark >= 60) {
            System.out.println("B");
        } else if (mark >= 40) {
            System.out.println("C");
        } else {
            System.out.println("F");
        }
    }
}
