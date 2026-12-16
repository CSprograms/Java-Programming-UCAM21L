// UCAM21L | Session 68 | S68W2
// Wait for Runnable worker to print supplied message then main prints Completed

public class WorkoutS68W2 {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println(args[0]);
        Thread worker = new Thread(task);
        worker.start();
        worker.join();
        System.out.println("Completed");
    }
}
