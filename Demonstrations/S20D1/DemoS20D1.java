// UCAM21L | Session 20 | S20D1
// Count constructed objects using a static member
public class DemoS20D1 {
    public static void main(String[] a) throws Exception {
        for(int i=0;i<Integer.parseInt(a[0]);i++)new Item();System.out.println(Item.count);
    }
    static class Item{static int count;Item(){count++;}}
}
