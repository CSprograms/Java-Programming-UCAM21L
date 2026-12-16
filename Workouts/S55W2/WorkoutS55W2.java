// UCAM21L | Session 55 | S55W2
// Create package geometry with area and perimeter classes, display both for rectangle
import geometry.Area;
import geometry.Perimeter;

public class WorkoutS55W2 {
    public static void main(String[] args) {
        int length = Integer.parseInt(args[0]);
        int width = Integer.parseInt(args[1]);
        int area = Area.rectangle(length, width);
        int perimeter = Perimeter.rectangle(length, width);
        System.out.println(area + " " + perimeter);
    }
}
