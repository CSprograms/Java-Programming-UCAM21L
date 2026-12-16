// UCAM21L | Session 67 | S67W2
// Create Runnable worker printing odd numbers up to n

class OddNumbers implements Runnable {
    private final int limit;

    OddNumbers(int limit) {
        this.limit = limit;
    }

    @Override
    public void run() {
        for (int i = 1; i <= limit; i += 2) {
            if (i > 1) System.out.print(" ");
            System.out.print(i);
        }
        System.out.println();
    }
}

public class WorkoutS67W2 {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(new OddNumbers(Integer.parseInt(args[0])));
        worker.start();
        worker.join();
    }
}
