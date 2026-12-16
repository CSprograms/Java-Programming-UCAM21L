// UCAM21L | Session 20 | S20W2
// Create a Circle class with static count and radius per object; construct one Circle per
// radius argument and print count followed by sum of radii.

class Circle {
    static int count;
    int radius;

    Circle(int radius) {
        this.radius = radius;
        count++;
    }
}

public class WorkoutS20W2 {
    public static void main(String[] args) {
        int sum = 0;
        for (String value : args) {
            Circle circle = new Circle(Integer.parseInt(value));
            sum += circle.radius;
        }
        System.out.println(Circle.count + " " + sum);
    }
}
