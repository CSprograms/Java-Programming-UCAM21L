// UCAM21L | Session 47 | S47D2
// Implement two interfaces for a numerical operation
public class DemoS47D2 {
    public static void main(String[] a) throws Exception {
        Value v=new Value();System.out.println(v.twice(Integer.parseInt(a[0]))+" "+v.square(Integer.parseInt(a[0])));
    }
    interface DoubleIt{int twice(int x);}interface SquareIt{int square(int x);}static class Value implements DoubleIt,SquareIt{public int twice(int x){return x*2;}public int square(int x){return x*x;}}
}
