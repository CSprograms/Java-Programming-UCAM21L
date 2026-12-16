// UCAM21L | Session 68 | S68D1
// Observe NEW before start and TERMINATED after join
public class DemoS68D1 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(()->System.out.println(a[0]));System.out.println(t.getState());t.start();t.join();System.out.println(t.getState());
    }
    
}
