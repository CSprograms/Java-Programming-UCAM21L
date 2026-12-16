// UCAM21L | Session 65 | S65D1
// Start a worker that prints a label, join before Main prints Done
public class DemoS65D1 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(()->System.out.println("Worker "+a[0]));t.start();t.join();System.out.println("Done");
    }
    
}
