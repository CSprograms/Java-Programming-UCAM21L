// UCAM21L | Session 25 | S25D2
// Use protected member through subclass method
public class DemoS25D2 {
    public static void main(String[] a) throws Exception {
        Sub s=new Sub();s.set(Integer.parseInt(a[0]));System.out.println(s.twice());
    }
    static class Base{protected int value;void set(int v){value=v;}}static class Sub extends Base{int twice(){return 2*value;}}
}
