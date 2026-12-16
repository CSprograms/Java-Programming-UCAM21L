// UCAM21L | Session 20 | S20D2
// Use a static palindrome helper
public class DemoS20D2 {
    public static void main(String[] a) throws Exception {
        System.out.println(pal(a[0]));
    }
    static boolean pal(String s){return s.equals(new StringBuilder(s).reverse().toString());}
}
