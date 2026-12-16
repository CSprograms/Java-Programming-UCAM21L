// UCAM21L | Session 22 | S22W1
// Override Animal sound in Dog or Cat; use parent reference

class Animal {
    String sound() { return "Unknown"; }
}

class Dog extends Animal {
    @Override
    String sound() { return "Bark"; }
}

class Cat extends Animal {
    @Override
    String sound() { return "Meow"; }
}

public class WorkoutS22W1 {
    public static void main(String[] args) {
        Animal animal = args[0].equals("dog") ? new Dog() : new Cat();
        System.out.println(animal.sound());
    }
}
