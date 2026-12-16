// UCAM21L | Session 67 | S67D2
// Run two Runnable instances sequentially by joining first
public class DemoS67D2 {
    public static void main(String[] a) throws Exception {
        Thread t=new Thread(new Task(a[0])),u=new Thread(new Task(a[1]));t.start();t.join();u.start();u.join();
    }
    static class Task implements Runnable{String s;Task(String s){this.s=s;}public void run(){System.out.println(s);}}
}
