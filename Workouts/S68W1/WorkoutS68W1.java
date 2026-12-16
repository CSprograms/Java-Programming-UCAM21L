// UCAM21L | Session 68 | S68W1
// Observe NEW and TERMINATED around a worker that prints square

public class WorkoutS68W1 {
    public static void main(String[] args) throws InterruptedException {
        int number = Integer.parseInt(args[0]);
        Thread worker = new Thread(() -> System.out.println((long) number * number));
        System.out.println(worker.getState());
        worker.start();
        worker.join();
        System.out.println(worker.getState());
    }
}
