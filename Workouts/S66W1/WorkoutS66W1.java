// UCAM21L | Session 66 | S66W1
// Extend Thread to print even numbers from 2 to n

class EvenNumbers extends Thread {
    private final int limit;

    EvenNumbers(int limit) {
        this.limit = limit;
    }

    @Override
    public void run() {
        for (int i = 2; i <= limit; i += 2) {
            if (i > 2) System.out.print(" ");
            System.out.print(i);
        }
        System.out.println();
    }
}

public class WorkoutS66W1 {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new EvenNumbers(Integer.parseInt(args[0]));
        worker.start();
        worker.join();
    }
}
