// UCAM21L | Session 66 | S66W2
// Extend Thread to print reverse of text

class ReverseText extends Thread {
    private final String text;

    ReverseText(String text) {
        this.text = text;
    }

    @Override
    public void run() {
        System.out.println(new StringBuilder(text).reverse());
    }
}

public class WorkoutS66W2 {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new ReverseText(args[0]);
        worker.start();
        worker.join();
    }
}
