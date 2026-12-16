// UCAM21L | Session 19 | S19D1
// Overload add for two and three integer parameters
public class DemoS19D1 {
    public static void main(String[] a) throws Exception {
        System.out.println(a.length==2?add(Integer.parseInt(a[0]),Integer.parseInt(a[1])):add(Integer.parseInt(a[0]),Integer.parseInt(a[1]),Integer.parseInt(a[2])));
    }
    static int add(int x,int y){return x+y;}static int add(int x,int y,int z){return x+y+z;}
}
