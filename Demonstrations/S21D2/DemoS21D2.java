// UCAM21L | Session 21 | S21D2
// Reuse a parent method in a child
public class DemoS21D2 {
    public static void main(String[] a) throws Exception {
        Child c=new Child();System.out.println(c.square(Integer.parseInt(a[0])));
    }
    static class Parent{int square(int x){return x*x;}}static class Child extends Parent{}
}
