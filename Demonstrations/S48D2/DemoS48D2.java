// UCAM21L | Session 48 | S48D2
// Use default method inherited by a class implementing an interface
public class DemoS48D2 {
    public static void main(String[] a) throws Exception {
        Scale s=new Impl();System.out.println(s.twice(Integer.parseInt(a[0])));
    }
    interface Scale{default int twice(int x){return x*2;}}static class Impl implements Scale{}
}
