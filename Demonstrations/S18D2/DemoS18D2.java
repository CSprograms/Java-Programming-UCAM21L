// UCAM21L | Session 18 | S18D2
// Overload constructors for a square or rectangle
public class DemoS18D2 {
    public static void main(String[] a) throws Exception {
        Rect r=a.length==1?new Rect(Integer.parseInt(a[0])):new Rect(Integer.parseInt(a[0]),Integer.parseInt(a[1]));System.out.println(r.area());
    }
    static class Rect{int l,w;Rect(int s){this(s,s);}Rect(int l,int w){this.l=l;this.w=w;}int area(){return l*w;}}
}
