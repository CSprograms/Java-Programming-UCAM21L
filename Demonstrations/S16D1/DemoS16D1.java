// UCAM21L | Session 16 | S16D1
// Model a rectangle class with length and width and an area method
public class DemoS16D1 {
    public static void main(String[] a) throws Exception {
        Rectangle r=new Rectangle();r.l=Integer.parseInt(a[0]);r.w=Integer.parseInt(a[1]);System.out.println(r.area());
    }
    static class Rectangle{int l,w;int area(){return l*w;}}
}
