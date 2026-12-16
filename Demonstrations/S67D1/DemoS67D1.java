// UCAM21L | Session 67 | S67D1
// Implement Runnable using named class; print doubled integer
public class DemoS67D1 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(new Task(Integer.parseInt(a[0])));t.start();t.join();
    }
    static class Task implements Runnable{int x;Task(int x){this.x=x;}public void run(){System.out.println(x*2);}}
}
