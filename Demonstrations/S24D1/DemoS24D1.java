// UCAM21L | Session 24 | S24D1
// Implement abstract Shape area using a square subclass
public class DemoS24D1 {
    public static void main(String[] a) throws Exception {
        Shape s=new Square(Integer.parseInt(a[0]));System.out.println(s.area());
    }
    static abstract class Shape{abstract int area();}static class Square extends Shape{int s;Square(int s){this.s=s;}int area(){return s*s;}}
}
