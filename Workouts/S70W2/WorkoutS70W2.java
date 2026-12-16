// UCAM21L | Session 70 | S70W2
// Two workers each add 1 to shared synchronized counter n times; report final value

class Counter {
    private long value;

    synchronized void increment() {
        value++;
    }

    synchronized long getValue() {
        return value;
    }
}

public class WorkoutS70W2 {
    public static void main(String[] args) throws InterruptedException {
        int repetitions = Integer.parseInt(args[0]);
        Counter counter = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < repetitions; i++) {
                counter.increment();
            }
        };
        Thread first = new Thread(task);
        Thread second = new Thread(task);
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println(counter.getValue());
    }
}
