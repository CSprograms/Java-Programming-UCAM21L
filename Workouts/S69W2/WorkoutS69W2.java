// UCAM21L | Session 69 | S69W2
// Start and join each of two workers sequentially to print supplied numbers in order

public class WorkoutS69W2 {
    public static void main(String[] args) throws InterruptedException {
        int firstValue = Integer.parseInt(args[0]);
        int secondValue = Integer.parseInt(args[1]);
        Thread first = new Thread(() -> System.out.println(firstValue));
        Thread second = new Thread(() -> System.out.println(secondValue));
        first.start();
        first.join();
        second.start();
        second.join();
    }
}
