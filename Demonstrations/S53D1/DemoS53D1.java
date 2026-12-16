// UCAM21L | Session 53 | S53D1
// Use public accessor for private field in another package
public class DemoS53D1 {
    public static void main(String[] a) throws Exception {
        System.out.println(new marks.Record(Integer.parseInt(a[0])).get());
    }
    
}
