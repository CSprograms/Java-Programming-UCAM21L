// UCAM21L | Session 22 | S22W2
// Create hierarchical inheritance: Square and Triangle perimeter (side s or a b c)

class Shape {
    int side;

    Shape(int side) {
        this.side = side;
    }
}

class Square extends Shape {
    Square(int side) { super(side); }

    int perimeter() { return 4 * side; }
}

class Triangle extends Shape {
    int second, third;

    Triangle(int a, int b, int c) {
        super(a);
        second = b;
        third = c;
    }

    int perimeter() { return side + second + third; }
}

public class WorkoutS22W2 {
    public static void main(String[] args) {
        if (args[0].equals("square")) {
            Square square = new Square(Integer.parseInt(args[1]));
            System.out.println(square.perimeter());
        } else {
            Triangle triangle = new Triangle(Integer.parseInt(args[1]), Integer.parseInt(args[2]), Integer.parseInt(args[3]));
            System.out.println(triangle.perimeter());
        }
    }
}
