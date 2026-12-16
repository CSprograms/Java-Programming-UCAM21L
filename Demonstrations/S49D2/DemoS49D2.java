// UCAM21L | Session 49 | S49D2
// Use java.util.Arrays to sort integers
public class DemoS49D2 {
    public static void main(String[] a) throws Exception {
        int[] x=ints(a);java.util.Arrays.sort(x);System.out.println(java.util.Arrays.toString(x));
    }
    
    static int[] ints(String[] a) { int[] result = new int[a.length]; for (int i=0;i<a.length;i++) result[i]=Integer.parseInt(a[i]); return result; }
}
