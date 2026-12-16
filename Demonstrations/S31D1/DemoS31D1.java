// UCAM21L | Session 31 | S31D1
// Read integer arguments into an array and print sum
public class DemoS31D1 {
    public static void main(String[] a) throws Exception {
        int[] x=ints(a);int s=0;for(int v:x)s+=v;System.out.println(s);
    }
    
    static int[] ints(String[] a) { int[] result = new int[a.length]; for (int i=0;i<a.length;i++) result[i]=Integer.parseInt(a[i]); return result; }
}
