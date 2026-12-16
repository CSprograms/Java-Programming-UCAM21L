// UCAM21L | Session 37 | S37D2
// Remove first element of nonempty Vector then print
public class DemoS37D2 {
    public static void main(String[] a) throws Exception {
        java.util.Vector<String> v=new java.util.Vector<>(java.util.Arrays.asList(a));v.remove(0);System.out.println(v);
    }
    
}
