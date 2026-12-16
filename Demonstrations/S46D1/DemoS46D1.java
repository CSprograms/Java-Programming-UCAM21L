// UCAM21L | Session 46 | S46D1
// Define Printable interface; implement for greeting
public class DemoS46D1 {
    public static void main(String[] a) throws Exception {
        Printable p=new Greeting();System.out.println(p.print(a[0]));
    }
    interface Printable{String print(String x);}static class Greeting implements Printable{public String print(String x){return "Hello "+x;}}
}
