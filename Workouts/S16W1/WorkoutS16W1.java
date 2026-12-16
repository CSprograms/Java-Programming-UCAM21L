// UCAM21L | Session 16 | S16W1
// Create a Circle class with radius and circumference (PI=3.14; two decimals)

class Circle {
    double radius;

    double circumference() {
        final double PI = 3.14;
        return 2 * PI * radius;
    }
}

public class WorkoutS16W1 {
    public static void main(String[] args) {
        Circle circle = new Circle();
        circle.radius = Double.parseDouble(args[0]);
        System.out.printf(java.util.Locale.ROOT, "%.2f%n", circle.circumference());
    }
}
