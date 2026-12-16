// UCAM21L | Session 70 | S70W1
// Catch arithmetic exception inside Runnable worker; join it

public class WorkoutS70W1 {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            try {
                System.out.println(Integer.parseInt(args[0]) / Integer.parseInt(args[1]));
            } catch (ArithmeticException ex) {
                System.out.println("Error");
            }
        };
        Thread worker = new Thread(task);
        worker.start();
        worker.join();
    }
}
