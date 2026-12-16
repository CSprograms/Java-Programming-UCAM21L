// UCAM21L | Session 46 | S46W2
// Define Area interface; implement for a rectangle

interface Area {
    int area();
}

class Rectangle implements Area {
    private int length, width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int area() { return length * width; }
}

public class WorkoutS46W2 {
    public static void main(String[] args) {
        Area shape = new Rectangle(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        System.out.println(shape.area());
    }
}
