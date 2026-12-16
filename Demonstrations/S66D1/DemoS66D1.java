// UCAM21L | Session 66 | S66D1
// Extend Thread; print a supplied message in run()
public class DemoS66D1 {
    public static void main(String[] a) throws Exception {
        Worker t=new Worker(a[0]);t.start();t.join();
    }
    static class Worker extends Thread{String msg;Worker(String m){msg=m;}public void run(){System.out.println(msg);}}
}
