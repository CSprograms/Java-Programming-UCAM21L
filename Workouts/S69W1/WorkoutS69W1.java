// UCAM21L | Session 69 | S69W1
// Start sleeping worker; interrupt and report Cancelled (message supplied)

public class WorkoutS69W1 {
    public static void main(String[] args) throws InterruptedException {
        String message = args[0];
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException ex) {
                System.out.println("Cancelled " + message);
            }
        });
        worker.start();
        // An interrupt just before sleep also causes InterruptedException.
        worker.interrupt();
        worker.join();
    }
}
