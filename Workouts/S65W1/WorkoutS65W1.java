// UCAM21L | Session 65 | S65W1
// Start worker to print sum of two integers; join before exit

public class WorkoutS65W1 {
    public static void main(String[] args) throws InterruptedException {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        Thread worker = new Thread(() -> System.out.println(a + b));
        worker.start();
        worker.join();
    }
}
