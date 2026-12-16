// UCAM21L | Session 50 | S50W1
// Create package shapes with public Rectangle class; import and print area
import shapes.Rectangle;

public class WorkoutS50W1 {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        System.out.println(rectangle.area());
    }
}
