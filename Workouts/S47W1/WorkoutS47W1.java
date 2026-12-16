// UCAM21L | Session 47 | S47W1
// Extend Shape interface with ColoredShape; print color and square area

interface Shape {
    int area();
}

interface ColoredShape extends Shape {
    String color();
}

class Square implements ColoredShape {
    private String color;
    private int side;

    Square(String color, int side) {
        this.color = color;
        this.side = side;
    }

    public String color() { return color; }
    public int area() { return side * side; }
}

public class WorkoutS47W1 {
    public static void main(String[] args) {
        ColoredShape shape = new Square(args[0], Integer.parseInt(args[1]));
        System.out.println(shape.color() + ":" + shape.area());
    }
}
