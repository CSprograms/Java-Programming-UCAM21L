// UCAM21L | Session 70 | S70D1
// Handle an uncaught worker exception with handler
public class DemoS70D1 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(()->{throw new IllegalStateException(a[0]);});t.setUncaughtExceptionHandler((th,e)->System.out.println("Caught "+e.getMessage()));t.start();t.join();
    }
    
}
