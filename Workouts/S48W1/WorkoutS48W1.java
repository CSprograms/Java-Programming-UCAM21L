// UCAM21L | Session 48 | S48W1
// Use an interface reference to select Add or Subtract implementations

interface Operation {
    int apply(int a, int b);
}

class Add implements Operation {
    public int apply(int a, int b) { return a + b; }
}

class Subtract implements Operation {
    public int apply(int a, int b) { return a - b; }
}

public class WorkoutS48W1 {
    public static void main(String[] args) {
        Operation operation = args[0].equals("add") ? new Add() : new Subtract();
        System.out.println(operation.apply(Integer.parseInt(args[1]), Integer.parseInt(args[2])));
    }
}
