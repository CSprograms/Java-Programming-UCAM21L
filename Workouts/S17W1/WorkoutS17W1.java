// UCAM21L | Session 17 | S17W1
// Create two Box objects and print each volume (l w h per box)

class Box {
    int length, width, height;

    int volume() {
        return length * width * height;
    }
}

public class WorkoutS17W1 {
    public static void main(String[] args) {
        Box first = new Box();
        first.length = Integer.parseInt(args[0]);
        first.width = Integer.parseInt(args[1]);
        first.height = Integer.parseInt(args[2]);
        Box second = new Box();
        second.length = Integer.parseInt(args[3]);
        second.width = Integer.parseInt(args[4]);
        second.height = Integer.parseInt(args[5]);
        System.out.println(first.volume() + " " + second.volume());
    }
}
