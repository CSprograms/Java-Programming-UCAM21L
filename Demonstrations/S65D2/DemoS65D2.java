// UCAM21L | Session 65 | S65D2
// Worker calculates square; main waits for completion
public class DemoS65D2 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(()->System.out.println(Integer.parseInt(a[0])*Integer.parseInt(a[0])));t.start();t.join();
    }
    
}
