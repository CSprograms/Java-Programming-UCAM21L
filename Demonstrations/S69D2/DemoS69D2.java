// UCAM21L | Session 69 | S69D2
// Use join to block main until worker completes
public class DemoS69D2 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(()->System.out.println(Integer.parseInt(a[0])*2));t.start();t.join();System.out.println("Main resumes");
    }
    
}
