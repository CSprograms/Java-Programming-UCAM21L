// UCAM21L | Session 23 | S23D2
// Inherit a final method without overriding it
public class DemoS23D2 {
    public static void main(String[] a) throws Exception {
        Child c=new Child();System.out.println(c.square(Integer.parseInt(a[0])));
    }
    static class Parent{final int square(int x){return x*x;}}static class Child extends Parent{}
}
