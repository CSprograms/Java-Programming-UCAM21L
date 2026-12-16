// UCAM21L | Session 39 | S39D2
// Replace first Vector element with supplied new value (arg0 replacement)
public class DemoS39D2 {
    public static void main(String[] a) throws Exception {
        java.util.Vector<String> v=new java.util.Vector<>(java.util.Arrays.asList(a).subList(1,a.length));v.set(0,a[0]);System.out.println(v);
    }
    
}
