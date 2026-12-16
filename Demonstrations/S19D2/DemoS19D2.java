// UCAM21L | Session 19 | S19D2
// Use this to distinguish field from parameter
public class DemoS19D2 {
    public static void main(String[] a) throws Exception {
        Value v=new Value();v.set(Integer.parseInt(a[0]));System.out.println(v.x);
    }
    static class Value{int x;void set(int x){this.x=x;}}
}
