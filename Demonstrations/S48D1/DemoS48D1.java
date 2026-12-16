// UCAM21L | Session 48 | S48D1
// Use interface constant as fixed discount of 10 percent
public class DemoS48D1 {
    public static void main(String[] a) throws Exception {
        System.out.println(Integer.parseInt(a[0])-Integer.parseInt(a[0])*Price.DISCOUNT/100);
    }
    interface Price{int DISCOUNT=10;}
}
