// UCAM21L | Session 53 | S53W1
// Create public subclass in a different package exposing protected parent value
import derived.Child;

public class WorkoutS53W1 {
    public static void main(String[] args) {
        Child child = new Child(Integer.parseInt(args[0]));
        System.out.println(child.getValue());
    }
}
