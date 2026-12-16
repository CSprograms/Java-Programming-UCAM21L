// UCAM21L | Session 67 | S67W1
// Implement Runnable to calculate factorial (0..10)

class Factorial implements Runnable {
    private final int limit;

    Factorial(int limit) {
        this.limit = limit;
    }

    @Override
    public void run() {
        int product = 1;
        for (int i = 2; i <= limit; i++) {
            product *= i;
        }
        System.out.println(product);
    }
}

public class WorkoutS67W1 {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(new Factorial(Integer.parseInt(args[0])));
        worker.start();
        worker.join();
    }
}
