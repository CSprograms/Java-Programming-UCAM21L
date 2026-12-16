// UCAM21L | Session 19 | S19W2
// Use this in constructor to initialize two dimensions; return perimeter

class Rectangle {
    int length, width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    int perimeter() {
        return 2 * (length + width);
    }
}

public class WorkoutS19W2 {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        System.out.println(rectangle.perimeter());
    }
}
