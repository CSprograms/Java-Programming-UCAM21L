// UCAM21L | Session 46 | S46W1
// Define interface Edible with howToEat(); implement it in Apple and Chicken. For argument
// apple print Slice it; for chicken print Cook it.

interface Edible {
    String howToEat();
}

class Apple implements Edible {
    public String howToEat() { return "Slice it"; }
}

class Chicken implements Edible {
    public String howToEat() { return "Cook it"; }
}

public class WorkoutS46W1 {
    public static void main(String[] args) {
        Edible food = args[0].equals("apple") ? new Apple() : new Chicken();
        System.out.println(food.howToEat());
    }
}
