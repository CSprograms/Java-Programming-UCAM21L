// UCAM21L | Session 53 | S53D2
// Call a package-private helper via public wrapper in same package
public class DemoS53D2 {
    public static void main(String[] a) throws Exception {
        System.out.println(safe.Access.run(Integer.parseInt(a[0])));
    }
    
}
