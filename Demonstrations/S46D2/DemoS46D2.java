// UCAM21L | Session 46 | S46D2
// Define Operation interface and implement multiplication
public class DemoS46D2 {
    public static void main(String[] a) throws Exception {
        Operation op=new Multiply();System.out.println(op.apply(Integer.parseInt(a[0]),Integer.parseInt(a[1])));
    }
    interface Operation{int apply(int a,int b);}static class Multiply implements Operation{public int apply(int a,int b){return a*b;}}
}
