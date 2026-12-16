// UCAM21L | Session 69 | S69D1
// Interrupt a sleeping worker; catch interruption and join
public class DemoS69D1 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(()->{try{Thread.sleep(10000);}catch(InterruptedException e){System.out.println("Stopped "+a[0]);Thread.currentThread().interrupt();}});t.start();t.interrupt();t.join();
    }
    
}
