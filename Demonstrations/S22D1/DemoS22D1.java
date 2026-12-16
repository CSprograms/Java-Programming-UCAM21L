// UCAM21L | Session 22 | S22D1
// Override Shape area in Rectangle
public class DemoS22D1 {
    public static void main(String[] a) throws Exception {
        Shape s=new Rect(Integer.parseInt(a[0]),Integer.parseInt(a[1]));System.out.println(s.area());
    }
    static class Shape{int area(){return 0;}}static class Rect extends Shape{int l,w;Rect(int l,int w){this.l=l;this.w=w;}@Override int area(){return l*w;}}
}
