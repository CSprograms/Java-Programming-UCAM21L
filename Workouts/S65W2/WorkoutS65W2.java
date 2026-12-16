// UCAM21L | Session 65 | S65W2
// Start and join the first worker before starting and joining the second

public class WorkoutS65W2 {
    public static void main(String[] args) throws InterruptedException {
        String firstValue = args[0];
        String secondValue = args[1];
        Thread first = new Thread(() -> System.out.println(firstValue));
        Thread second = new Thread(() -> System.out.println(secondValue));
        first.start();
        first.join();
        second.start();
        second.join();
    }
}
