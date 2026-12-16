// UCAM21L | Session 39 | S39D1
// Sum integers while traversing Vector
public class DemoS39D1 {
    public static void main(String[] a) throws Exception {
        java.util.Vector<Integer> v=new java.util.Vector<>();for(String x:a)v.add(Integer.parseInt(x));int s=0;for(int x:v)s+=x;System.out.println(s);
    }
    
}
