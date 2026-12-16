// UCAM21L | Session 17 | S17D1
// Create two Counter objects with independent counts; increment the first
public class DemoS17D1 {
    public static void main(String[] a) throws Exception {
        Counter x=new Counter(),y=new Counter();x.value=Integer.parseInt(a[0]);y.value=Integer.parseInt(a[1]);x.inc();System.out.println(x.value+" "+y.value);
    }
    static class Counter{int value;void inc(){value++;}}
}
