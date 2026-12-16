// UCAM21L | Session 68 | S68D2
// Check isAlive before start and after join
public class DemoS68D2 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(()->System.out.println(a[0]));System.out.println(t.isAlive());t.start();t.join();System.out.println(t.isAlive());
    }
    
}
