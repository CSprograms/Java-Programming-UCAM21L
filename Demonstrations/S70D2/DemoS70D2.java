// UCAM21L | Session 70 | S70D2
// Use synchronized counter shared by two workers, each increments n times
public class DemoS70D2 {
    public static void main(String[] a) throws Exception {
        Counter c=new Counter();Runnable r=()->{for(int i=0;i<Integer.parseInt(a[0]);i++)c.inc();};Thread t=new Thread(r),u=new Thread(r);t.start();u.start();t.join();u.join();System.out.println(c.value);
    }
    static class Counter{int value;synchronized void inc(){value++;}}
}
