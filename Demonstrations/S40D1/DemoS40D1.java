// UCAM21L | Session 40 | S40D1
// Count words starting with supplied character (first argument)
public class DemoS40D1 {
    public static void main(String[] a) throws Exception {
        int c=0;for(int i=1;i<a.length;i++)if(a[i].startsWith(a[0]))c++;System.out.println(c);
    }
    
}
