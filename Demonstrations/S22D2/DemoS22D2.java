// UCAM21L | Session 22 | S22D2
// Demonstrate multilevel inheritance through three classes
public class DemoS22D2 {
    public static void main(String[] a) throws Exception {
        C c=new C();System.out.println(c.twice(Integer.parseInt(a[0])));
    }
    static class A{int twice(int x){return x*2;}}static class B extends A{}static class C extends B{}
}
